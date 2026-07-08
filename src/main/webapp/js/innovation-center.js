(function () {
  function all(selector) {
    return Array.prototype.slice.call(document.querySelectorAll(selector));
  }

  document.addEventListener("DOMContentLoaded", function () {
    all("[data-panel-target]").forEach(function (button) {
      button.addEventListener("click", function () {
        var target = button.getAttribute("data-panel-target");
        all("[data-panel-target]").forEach(function (item) {
          item.classList.toggle("active", item === button);
        });
        all("[data-panel]").forEach(function (panel) {
          panel.classList.toggle("active", panel.getAttribute("data-panel") === target);
        });
      });
    });

    var refresh = document.getElementById("refreshRecommend");
    if (refresh) {
      refresh.addEventListener("click", function () {
        var grid = document.getElementById("recommendGrid");
        if (!grid) return;
        grid.appendChild(grid.firstElementChild);
      });
    }

    var sortHeat = document.getElementById("sortHeat");
    if (sortHeat) {
      sortHeat.addEventListener("click", function () {
        var list = document.getElementById("heatList");
        all("#heatList li").sort(function (a, b) {
          return Number(b.getAttribute("data-score")) - Number(a.getAttribute("data-score"));
        }).forEach(function (item) {
          list.appendChild(item);
        });
      });
    }

    var toggle = document.getElementById("toggleRanking");
    if (toggle) {
      var highOnly = false;
      toggle.addEventListener("click", function () {
        highOnly = !highOnly;
        toggle.textContent = highOnly ? "查看全部" : "只看高分";
        all("#rankingTable tr[data-score]").forEach(function (row) {
          row.style.display = highOnly && Number(row.getAttribute("data-score")) < 60 ? "none" : "";
        });
      });
    }
  });
})();
