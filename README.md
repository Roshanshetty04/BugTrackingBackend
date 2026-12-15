# Incident / Bug Tracker (mini Jira)

A console-based bug tracking application built with **Core Java, JDBC and MySQL**.
Users can raise bug tickets, assign them to developers, move them through a
lifecycle, and see a full history of every status change, plus simple reports.

## What it does

- Add users with a role (Reporter, Developer, QA, Admin)
- Raise a ticket with a title, description and severity
- Assign a ticket to a developer
- Change a ticket's status: `OPEN -> IN_PROGRESS -> RESOLVED -> CLOSED`
- Keep a history of every status change (who changed it and when)
- Reports: open tickets by severity, average resolution time

## Tech used

| Part | Tool |
|---|---|
| Language | Core Java |
| Database access | JDBC (`PreparedStatement`, transactions) |
| Database | MySQL (managed with MySQL Workbench) |
| IDE | Eclipse |
| Version control | Git and GitHub |

## Project structure

```
BugTrackingBackend
 ├── src
 │    └── com.roshan.bugtracker
 │         ├── connect   -> DBConnection.java        (opens the MySQL connection)
 │         ├── dto       -> User, Ticket, StatusHistory (data carried between layers)
 │         ├── dao       -> UserDao, TicketDao + Impl  (all SQL lives here)
 │         └── user      -> Main.java                  (console menu)
 └── database
      └── schema.sql                                   (tables + sample data)
```

| Package | Job |
|---|---|
| `connect` | Connects Java to MySQL |
| `dto` | Plain classes holding one record's data (no SQL, no menus) |
| `dao` | Runs the SQL queries |
| `user` | Shows the menu and reads input with `Scanner` |

## Database design

Three tables:

| Table | Purpose | Key columns |
|---|---|---|
| `users` | People using the system | `user_id` (PK), `email` (UNIQUE), `role` |
| `tickets` | Bugs / incidents | `ticket_id` (PK), `severity`, `status`, `reported_by` (FK), `assigned_to` (FK), `created_at`, `resolved_at` |
| `status_history` | Diary of every status change | `history_id` (PK), `ticket_id` (FK), `old_status`, `new_status`, `changed_by` (FK), `changed_at` |

Relationships:

- One user can report many tickets, and one user can be assigned many tickets
- One ticket has many history rows

### Allowed values

- **Role:** `REPORTER`, `DEVELOPER`, `QA`, `ADMIN`
- **Severity:** `LOW`, `MEDIUM`, `HIGH`, `CRITICAL`
- **Status:** `OPEN`, `IN_PROGRESS`, `RESOLVED`, `CLOSED`

### Sample data

`users`

| user_id | name | email | role |
|---|---|---|---|
| 1 | Roshan | roshan@mail.com | QA |
| 2 | Arjun | arjun@mail.com | DEVELOPER |
| 3 | Meena | meena@mail.com | REPORTER |

`tickets`

| ticket_id | title | severity | status | reported_by | assigned_to |
|---|---|---|---|---|---|
| 1 | Login button not working | HIGH | IN_PROGRESS | 3 | 2 |
| 2 | Typo on home page | LOW | RESOLVED | 1 | 2 |
| 3 | App crashes on save | CRITICAL | OPEN | 3 | NULL |

`status_history`

| history_id | ticket_id | old_status | new_status | changed_by |
|---|---|---|---|---|
| 1 | 1 | NULL | OPEN | 3 |
| 2 | 1 | OPEN | IN_PROGRESS | 2 |
| 3 | 2 | NULL | OPEN | 1 |
| 4 | 2 | OPEN | RESOLVED | 2 |

## How to run it

### 1. Prerequisites

- JDK installed
- Eclipse IDE
- MySQL Server and MySQL Workbench
- MySQL Connector/J (`.jar` file)

### 2. Set up the database

1. Open MySQL Workbench and connect to your local server
2. Open `database/schema.sql` (File -> Open SQL Script)
3. Click **Execute** (lightning bolt)

This creates the `bug_tracker` database, the three tables and the sample data.

### 3. Set up the project

1. Clone the repo, or in Eclipse: File -> Import -> Git -> Projects from Git -> Clone URI
2. Right-click the project -> Build Path -> Add External JARs -> select the MySQL Connector/J jar
3. Open `DBConnection.java` and put in your own MySQL username and password:

```java
private static final String URL = "jdbc:mysql://localhost:3306/bug_tracker";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

### 4. Run

Right-click `Main.java` -> Run As -> Java Application.

## Example usage

```
1: Add user
2: Raise ticket
3: Assign ticket
4: Change status
5: View ticket history
6: Reports
0: Exit
```

**Raising a ticket**

```
Choice: 2
Title: Search page is slow
Description: Takes 10 seconds to load results
Severity (LOW/MEDIUM/HIGH/CRITICAL): HIGH
Reported by (user id): 1
Ticket raised with id 4
```

**Changing a status**

```
Choice: 4
Ticket id: 4
New status: IN_PROGRESS
Your user id: 2
Status updated
```

**Viewing history**

```
Choice: 5
Ticket id: 4
OPEN -> (new)         by Roshan
IN_PROGRESS <- OPEN   by Arjun
```

**Reports**

```
Open tickets by severity
HIGH      2
CRITICAL  1

Average resolution time: 14.5 hours
```

(Output is illustrative; exact formatting depends on the code.)

## Useful SQL queries

Open tickets by severity:

```sql
SELECT severity, COUNT(*) AS open_tickets
FROM tickets
WHERE status IN ('OPEN', 'IN_PROGRESS')
GROUP BY severity;
```

Average resolution time in hours:

```sql
SELECT AVG(TIMESTAMPDIFF(HOUR, created_at, resolved_at)) AS avg_hours
FROM tickets
WHERE resolved_at IS NOT NULL;
```

History of one ticket:

```sql
SELECT h.old_status, h.new_status, u.name AS changed_by, h.changed_at
FROM status_history h
JOIN users u ON u.user_id = h.changed_by
WHERE h.ticket_id = 1
ORDER BY h.changed_at;
```

## Key concepts used

- **JDBC with `PreparedStatement`:** parameterised queries, which prevent SQL injection
- **Transactions (commit / rollback):** changing a status updates the ticket and writes its history row together, so they never go out of sync
- **DTO and DAO pattern:** data classes, and database logic kept separate from the menu
- **Foreign keys and constraints:** keep the data consistent

## Team

- Roshan - https://github.com/Roshanshetty04
- Partner 1 - (add GitHub link)
- Partner 2 - (add GitHub link)

## Future improvements

- Login with roles and permissions
- Validation of allowed status changes (for example, no jumping from OPEN to CLOSED)
- A GUI or web front end
