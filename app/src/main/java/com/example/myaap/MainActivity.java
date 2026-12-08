<!DOCTYPE html>
<html lang="ar" dir="rtl">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>لعبة إكس-أو | Tic Tac Toe</title>
  <style>
    :root {
      --bg-dark: #0b1120;
      --card-bg: #111827;
      --cell-bg: #1e293b;
      --cell-hover: #273549;
      --text-main: #f8fafc;
      --text-muted: #94a3b8;
      --x-color: #38bdf8;
      --o-color: #f43f5e;
      --win-bg: rgba(34, 197, 94, 0.2);
      --win-border: #22c55e;
      --accent: #3b82f6;
      --border: rgba(148, 163, 184, 0.16);
    }

    * {
      box-sizing: border-box;
      margin: 0;
      padding: 0;
      font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
      -webkit-tap-highlight-color: transparent;
    }

    body {
      min-height: 100vh;
      background: radial-gradient(circle at top, #172554 0%, var(--bg-dark) 60%);
      color: var(--text-main);
      display: flex;
      align-items: center;
      justify-content: center;
      padding: 16px;
    }

    .app-container {
      width: 100%;
      max-width: 440px;
      background: var(--card-bg);
      border: 1px solid var(--border);
      border-radius: 24px;
      padding: 22px;
      box-shadow: 0 20px 50px rgba(0, 0, 0, 0.45);
    }

    .header {
      text-align: center;
      margin-bottom: 18px;
    }

    .header h1 {
      font-size: 1.65rem;
      font-weight: 800;
      letter-spacing: 0.3px;
      margin-bottom: 4px;
    }

    .header p {
      font-size: 0.88rem;
      color: var(--text-muted);
    }

    .controls-bar {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 10px;
      margin-bottom: 16px;
    }

    select {
      width: 100%;
      padding: 10px 12px;
      border-radius: 12px;
      border: 1px solid var(--border);
      background: var(--cell-bg);
      color: var(--text-main);
      font-size: 0.9rem;
      font-weight: 600;
      outline: none;
      cursor: pointer;
    }

    select:disabled {
      opacity: 0.45;
      cursor: not-allowed;
    }

    .scoreboard {
      display: grid;
      grid-template-columns: repeat(3, 1fr);
      gap: 10px;
      margin-bottom: 16px;
    }

    .score-box {
      background: var(--cell-bg);
      border: 1px solid var(--border);
      border-radius: 14px;
      padding: 10px 8px;
      text-align: center;
    }

    .score-label {
      font-size: 0.78rem;
      color: var(--text-muted);
      margin-bottom: 4px;
    }

    .score-value {
      font-size: 1.3rem;
      font-weight: 800;
    }

    .score-x .score-value { color: var(--x-color); }
    .score-o .score-value { color: var(--o-color); }
    .score-draw .score-value { color: #eab308; }

    .status-banner {
      background: rgba(59, 130, 246, 0.14);
      border: 1px solid rgba(59, 130, 246, 0.35);
      border-radius: 14px;
      padding: 12px;
      text-align: center;
      font-size: 1rem;
      font-weight: 700;
      margin-bottom: 18px;
      min-height: 46px;
      display: flex;
      align-items: center;
      justify-content: center;
    }

    .status-banner.win {
      background: rgba(34, 197, 94, 0.16);
      border-color: rgba(34, 197, 94, 0.45);
      color: #86efac;
    }

    .status-banner.draw {
      background: rgba(234, 179, 8, 0.16);
      border-color: rgba(234, 179, 8, 0.45);
      color: #fde047;
    }

    .board {
      display: grid;
      grid-template-columns: repeat(3, 1fr);
      gap: 12px;
      aspect-ratio: 1 / 1;
      margin-bottom: 18px;
    }

    .cell {
      background: var(--cell-bg);
      border: 1px solid var(--border);
      border-radius: 18px;
      font-size: clamp(2.2rem, 8vw, 3.1rem);
      font-weight: 900;
      display: flex;
      align-items: center;
      justify-content: center;
      cursor: pointer;
      transition: transform 0.14s ease, background 0.18s ease, border-color 0.18s ease;
      user-select: none;
    }

    .cell:hover:not(:disabled) {
      background: var(--cell-hover);
      transform: translateY(-2px);
    }

    .cell:active:not(:disabled) {
      transform: scale(0.96);
    }

    .cell:disabled {
      cursor: default;
    }

    .cell.x {
      color: var(--x-color);
      text-shadow: 0 0 18px rgba(56, 189, 248, 0.35);
    }

    .cell.o {
      color: var(--o-color);
      text-shadow: 0 0 18px rgba(244, 63, 94, 0.35);
    }

    .cell.winning {
      background: var(--win-bg);
      border-color: var(--win-border);
      animation: pulseWin 0.7s ease infinite alternate;
    }

    @keyframes pulseWin {
      from { transform: scale(1); }
      to { transform: scale(1.04); }
    }

    .actions {
      display: grid;
      grid-template-columns: 2fr 1fr;
      gap: 10px;
    }

    button.btn {
      padding: 12px 14px;
      border-radius: 14px;
      border: none;
      font-size: 0.95rem;
      font-weight: 700;
      cursor: pointer;
      transition: opacity 0.15s ease, transform 0.12s ease;
    }

    button.btn:active {
      transform: scale(0.98);
    }

    .btn-primary {
      background: var(--accent);
      color: #fff;
    }

    .btn-secondary {
      background: var(--cell-bg);
      color: var(--text-main);
      border: 1px solid var(--border);
    }

    .btn-primary:hover {
      opacity: 0.92;
    }

    .btn-secondary:hover {
      background: var(--cell-hover);
    }
  </style>
</head>
<body>
  <main class="app-container">
    <header class="header">
      <h1>إكس - أو (Tic Tac Toe)</h1>
      <p>العب ضد صديقك أو تحدَّ الذكاء الاصطناعي</p>
    </header>

    <section class="controls-bar">
      <select id="modeSelect" aria-label="وضع اللعب">
        <option value="ai">ضد الذكاء الاصطناعي (AI)</option>
        <option value="pvp">لاعبان (2 Players)</option>
      </select>

      <select id="difficultySelect" aria-label="مستوى الذكاء الاصطناعي">
        <option value="hard">صعب (لا يُهزم)</option>
        <option value="medium">متوسط</option>
        <option value="easy">سهل</option>
      </select>
    </section>

    <section class="scoreboard">
      <div class="score-box score-x">
        <div class="score-label" id="labelX">اللاعب (X)</div>
        <div class="score-value" id="scoreX">0</div>
      </div>
      <div class="score-box score-draw">
        <div class="score-label">تعادل</div>
        <div class="score-value" id="scoreDraw">0</div>
      </div>
      <div class="score-box score-o">
        <div class="score-label" id="labelO">الذكاء (O)</div>
        <div class="score-value" id="scoreO">0</div>
      </div>
    </section>

    <div class="status-banner" id="statusBanner">دور اللاعب X</div>

    <section class="board" id="board" aria-label="لوحة اللعب">
      <button class="cell" data-index="0" aria-label="خانة 1"></button>
      <button class="cell" data-index="1" aria-label="خانة 2"></button>
      <button class="cell" data-index="2" aria-label="خانة 3"></button>
      <button class="cell" data-index="3" aria-label="خانة 4"></button>
      <button class="cell" data-index="4" aria-label="خانة 5"></button>
      <button class="cell" data-index="5" aria-label="خانة 6"></button>
      <button class="cell" data-index="6" aria-label="خانة 7"></button>
      <button class="cell" data-index="7" aria-label="خانة 8"></button>
      <button class="cell" data-index="8" aria-label="خانة 9"></button>
    </section>

    <section class="actions">
      <button class="btn btn-primary" id="restartRoundBtn">جولة جديدة</button>
      <button class="btn btn-secondary" id="resetScoresBtn">تصفير النقاط</button>
    </section>
  </main>

  <script>
    const WINNING_COMBOS = [
      [0, 1, 2],
      [3, 4, 5],
      [6, 7, 8],
      [0, 3, 6],
      [1, 4, 7],
      [2, 5, 8],
      [0, 4, 8],
      [2, 4, 6]
    ];

    const cells = Array.from(document.querySelectorAll(".cell"));
    const statusBanner = document.getElementById("statusBanner");
    const modeSelect = document.getElementById("modeSelect");
    const difficultySelect = document.getElementById("difficultySelect");
    const restartRoundBtn = document.getElementById("restartRoundBtn");
    const resetScoresBtn = document.getElementById("resetScoresBtn");

    const scoreXEl = document.getElementById("scoreX");
    const scoreOEl = document.getElementById("scoreO");
    const scoreDrawEl = document.getElementById("scoreDraw");
    const labelXEl = document.getElementById("labelX");
    const labelOEl = document.getElementById("labelO");

    let board = Array(9).fill(null);
    let currentPlayer = "X";
    let gameOver = false;
    let scores = loadScores();

    function loadScores() {
      try {
        const saved = JSON.parse(localStorage.getItem("tic_tac_toe_scores_v1"));
        if (saved && typeof saved.X === "number" && typeof saved.O === "number" && typeof saved.draw === "number") {
          return saved;
        }
      } catch (_) {}
      return { X: 0, O: 0, draw: 0 };
    }

    function saveScores() {
      try {
        localStorage.setItem("tic_tac_toe_scores_v1", JSON.stringify(scores));
      } catch (_) {}
    }

    function updateScoreboardUI() {
      const isAI = modeSelect.value === "ai";
      labelXEl.textContent = isAI ? "أنت (X)" : "اللاعب 1 (X)";
      labelOEl.textContent = isAI ? "الذكاء (O)" : "اللاعب 2 (O)";
      difficultySelect.disabled = !isAI;

      scoreXEl.textContent = scores.X;
      scoreOEl.textContent = scores.O;
      scoreDrawEl.textContent = scores.draw;
    }

    function setStatus(text, type = "") {
      statusBanner.textContent = text;
      statusBanner.className = "status-banner" + (type ? ` ${type}` : "");
    }

    function checkWinner(state) {
      for (const combo of WINNING_COMBOS) {
        const [a, b, c] = combo;
        if (state[a] && state[a] === state[b] && state[a] === state[c]) {
          return { winner: state[a], combo };
        }
      }
      if (state.every((cell) => cell !== null)) {
        return { winner: "draw", combo: [] };
      }
      return null;
    }

    function renderBoard(winningCombo = []) {
      cells.forEach((cell, idx) => {
        const val = board[idx];
        cell.textContent = val || "";
        cell.className = "cell";
        if (val === "X") cell.classList.add("x");
        if (val === "O") cell.classList.add("o");
        if (winningCombo.includes(idx)) cell.classList.add("winning");
        cell.disabled = Boolean(val) || gameOver || (modeSelect.value === "ai" && currentPlayer === "O");
      });
    }

    function handleRoundEnd(result) {
      gameOver = true;
      if (result.winner === "draw") {
        scores.draw += 1;
        saveScores();
        updateScoreboardUI();
        renderBoard();
        setStatus("تعادل! جولة قوية", "draw");
        return;
      }

      scores[result.winner] += 1;
      saveScores();
      updateScoreboardUI();
      renderBoard(result.combo);

      const isAI = modeSelect.value === "ai";
      if (result.winner === "X") {
        setStatus(isAI ? "مبروك! أنت فزت (X)" : "فاز اللاعب 1 (X)", "win");
      } else {
        setStatus(isAI ? "فاز الذكاء الاصطناعي (O)" : "فاز اللاعب 2 (O)", "win");
      }
    }

    function makeMove(index, player) {
      if (gameOver || board[index] !== null) return false;
      board[index] = player;

      const result = checkWinner(board);
      if (result) {
        handleRoundEnd(result);
        return true;
      }

      currentPlayer = player === "X" ? "O" : "X";
      const isAI = modeSelect.value === "ai";
      if (isAI && currentPlayer === "O") {
        setStatus("الذكاء الاصطناعي يفكر...");
        renderBoard();
        setTimeout(aiMove, 260);
      } else {
        setStatus(
          isAI
            ? "دورك الآن (X)"
            : currentPlayer === "X"
            ? "دور اللاعب 1 (X)"
            : "دور اللاعب 2 (O)"
        );
        renderBoard();
      }
      return true;
    }

    function getAvailableMoves(state) {
      return state
        .map((val, idx) => (val === null ? idx : null))
        .filter((idx) => idx !== null);
    }

    function minimax(state, depth, isMaximizing) {
      const outcome = checkWinner(state);
      if (outcome) {
        if (outcome.winner === "O") return 10 - depth;
        if (outcome.winner === "X") return depth - 10;
        return 0;
      }

      const available = getAvailableMoves(state);

      if (isMaximizing) {
        let bestScore = -Infinity;
        for (const move of available) {
          state[move] = "O";
          const score = minimax(state, depth + 1, false);
          state[move] = null;
          bestScore = Math.max(bestScore, score);
        }
        return bestScore;
      } else {
        let bestScore = Infinity;
        for (const move of available) {
          state[move] = "X";
          const score = minimax(state, depth + 1, true);
          state[move] = null;
          bestScore = Math.min(bestScore, score);
        }
        return bestScore;
      }
    }

    function getBestAIMove(state) {
      const available = getAvailableMoves(state);
      if (available.length === 9) {
        const starters = [0, 2, 4, 6, 8];
        return starters[Math.floor(Math.random() * starters.length)];
      }

      let bestMove = available[0];
      let bestScore = -Infinity;

      for (const move of available) {
        state[move] = "O";
        const score = minimax(state, 0, false);
        state[move] = null;
        if (score > bestScore) {
          bestScore = score;
          bestMove = move;
        }
      }
      return bestMove;
    }

    function aiMove() {
      if (gameOver || currentPlayer !== "O") return;
      const available = getAvailableMoves(board);
      if (available.length === 0) return;

      const difficulty = difficultySelect.value;
      let chosenMove;

      if (difficulty === "easy") {
        chosenMove = available[Math.floor(Math.random() * available.length)];
      } else if (difficulty === "medium") {
        chosenMove = Math.random() < 0.55
          ? getBestAIMove([...board])
          : available[Math.floor(Math.random() * available.length)];
      } else {
        chosenMove = getBestAIMove([...board]);
      }

      makeMove(chosenMove, "O");
    }

    function startNewRound() {
      board = Array(9).fill(null);
      currentPlayer = "X";
      gameOver = false;
      updateScoreboardUI();
      setStatus(modeSelect.value === "ai" ? "دورك الآن (X)" : "دور اللاعب 1 (X)");
      renderBoard();
    }

    cells.forEach((cell) => {
      cell.addEventListener("click", () => {
        const index = Number(cell.dataset.index);
        if (modeSelect.value === "ai" && currentPlayer !== "X") return;
        makeMove(index, currentPlayer);
      });
    });

    modeSelect.addEventListener("change", () => {
      scores = { X: 0, O: 0, draw: 0 };
      saveScores();
      startNewRound();
    });

    difficultySelect.addEventListener("change", () => {
      startNewRound();
    });

    restartRoundBtn.addEventListener("click", () => {
      startNewRound();
    });

    resetScoresBtn.addEventListener("click", () => {
      scores = { X: 0, O: 0, draw: 0 };
      saveScores();
      startNewRound();
    });

    // تهيئة أولية
    startNewRound();
  </script>
</body>
</html>
