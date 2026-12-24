# Library Management System (SE_2024_016)

A Java Swing library system with SQLite persistence, borrowing, returns, fines, search, reports, and background import.

## Features
- Add, borrow, and return books, DVDs, and magazines
- Student and staff members with different loan limits
- Fine calculation for overdue items
- Search and loan reports
- SQLite database (`library.db`) so data survives restarts
- Background import of sample books with a progress bar (SwingWorker), so the UI never freezes
- Thread-safe borrowing with `synchronized` (see `RaceDemo`)

## How to Run
1. Open the project in IntelliJ IDEA.
2. Make sure `lib/sqlite-jdbc.jar` is added as a library.
3. Run `src/lms/GuiMain.java`.

## Threads (Week 12)
`ImportWorker extends SwingWorker` runs the import on a background thread and publishes progress to the EDT, updating the `JProgressBar`. `RaceDemo` shows two threads borrowing the same book: without `synchronized` both succeed, with it only one succeeds.

![Threads](docs/threads-week12.png)