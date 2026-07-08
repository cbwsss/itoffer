package com.qst.itoffer.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBInitializer {

    private static final String INIT_SQL = "/db/itoffer.sql";

    public static void initializeIfNeeded() {
        String databaseName = extractDatabaseName(DBUtil.url);
        if (databaseName == null || databaseName.length() == 0) {
            DBUtil.logException("Database name not found in JDBC url", new IllegalStateException(DBUtil.url));
            return;
        }

        try {
            createDatabaseIfNeeded(databaseName);
            if (hasTables(databaseName)) {
                return;
            }
            runInitSql();
        } catch (Exception e) {
            DBUtil.logException("Failed to initialize database", e);
        }
    }

    private static void createDatabaseIfNeeded(String databaseName) throws SQLException {
        String serverUrl = toServerUrl(DBUtil.url);
        try (Connection conn = DriverManager.getConnection(serverUrl, DBUtil.user, DBUtil.password);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + escapeIdentifier(databaseName)
                    + "` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci");
        }
    }

    private static boolean hasTables(String databaseName) throws SQLException {
        String sql = "SELECT COUNT(*) FROM information_schema.tables WHERE table_schema = ?";
        try (Connection conn = DBUtil.getConnection()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, databaseName);
                try (ResultSet rs = pstmt.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        }
    }

    private static void runInitSql() throws SQLException, IOException {
        InputStream input = DBInitializer.class.getResourceAsStream(INIT_SQL);
        if (input == null) {
            throw new IOException("Initialization SQL not found: " + INIT_SQL);
        }

        try (Connection conn = DBUtil.getConnection()) {
            if (conn == null) {
                throw new SQLException("Database connection is null");
            }
            try (Statement stmt = conn.createStatement()) {
                for (String sql : splitStatements(readSql(input))) {
                    if (sql.trim().length() > 0) {
                        stmt.execute(sql);
                    }
                }
            }
        }
    }

    private static String readSql(InputStream input) throws IOException {
        StringBuilder sql = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sql.append(line).append('\n');
            }
        }
        return sql.toString();
    }

    private static java.util.List<String> splitStatements(String sql) {
        java.util.List<String> statements = new java.util.ArrayList<String>();
        StringBuilder current = new StringBuilder();
        boolean inSingleQuote = false;
        boolean inDoubleQuote = false;
        boolean inBacktick = false;

        for (int i = 0; i < sql.length(); i++) {
            char c = sql.charAt(i);
            char next = i + 1 < sql.length() ? sql.charAt(i + 1) : '\0';

            if (!inSingleQuote && !inDoubleQuote && !inBacktick) {
                if (c == '-' && next == '-' && isLineCommentStart(sql, i)) {
                    i = skipLine(sql, i);
                    continue;
                }
                if (c == '#') {
                    i = skipLine(sql, i);
                    continue;
                }
                if (c == '/' && next == '*') {
                    i = skipBlockComment(sql, i);
                    continue;
                }
            }

            if (c == '\'' && !inDoubleQuote && !inBacktick) {
                inSingleQuote = !inSingleQuote || isEscaped(sql, i);
            } else if (c == '"' && !inSingleQuote && !inBacktick) {
                inDoubleQuote = !inDoubleQuote || isEscaped(sql, i);
            } else if (c == '`' && !inSingleQuote && !inDoubleQuote) {
                inBacktick = !inBacktick;
            }

            if (c == ';' && !inSingleQuote && !inDoubleQuote && !inBacktick) {
                statements.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        if (current.toString().trim().length() > 0) {
            statements.add(current.toString());
        }
        return statements;
    }

    private static boolean isLineCommentStart(String sql, int index) {
        return index + 2 >= sql.length() || Character.isWhitespace(sql.charAt(index + 2));
    }

    private static int skipLine(String sql, int index) {
        int i = index;
        while (i < sql.length() && sql.charAt(i) != '\n') {
            i++;
        }
        return i;
    }

    private static int skipBlockComment(String sql, int index) {
        int end = sql.indexOf("*/", index + 2);
        return end < 0 ? sql.length() - 1 : end + 1;
    }

    private static boolean isEscaped(String sql, int index) {
        int count = 0;
        for (int i = index - 1; i >= 0 && sql.charAt(i) == '\\'; i--) {
            count++;
        }
        return count % 2 == 1;
    }

    private static String extractDatabaseName(String url) {
        String mainUrl = stripQuery(url);
        int prefixEnd = "jdbc:mysql://".length();
        int slash = mainUrl.indexOf('/', prefixEnd);
        if (slash < 0 || slash + 1 >= mainUrl.length()) {
            return null;
        }
        return mainUrl.substring(slash + 1);
    }

    private static String toServerUrl(String url) {
        String mainUrl = stripQuery(url);
        String query = "";
        int queryIndex = url.indexOf('?');
        if (queryIndex >= 0) {
            query = url.substring(queryIndex);
        }
        int prefixEnd = "jdbc:mysql://".length();
        int slash = mainUrl.indexOf('/', prefixEnd);
        return slash < 0 ? url : mainUrl.substring(0, slash + 1) + query;
    }

    private static String stripQuery(String url) {
        int queryIndex = url.indexOf('?');
        return queryIndex >= 0 ? url.substring(0, queryIndex) : url;
    }

    private static String escapeIdentifier(String identifier) {
        return identifier.replace("`", "``");
    }
}
