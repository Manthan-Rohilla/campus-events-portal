<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Campus Events Portal</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f6f9; color: #222; margin: 0; }
        header { background: #2c3e50; color: #fff; padding: 14px 24px; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 12px; }
        .container { max-width: 960px; margin: 22px auto; padding: 0 16px; }
        .box { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px; margin-bottom: 18px; }
        .msg { background: #d4edda; border: 1px solid #c3e6cb; color: #155724; padding: 10px 14px; border-radius: 5px; margin-bottom: 16px; }
        .grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(270px, 1fr)); gap: 14px; }
        .card { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 15px; }
        .badge { background: #e9ecef; color: #333; padding: 3px 8px; border-radius: 4px; font-size: 0.75rem; font-weight: bold; }
        .btn { padding: 7px 12px; border: none; border-radius: 4px; cursor: pointer; font-weight: 600; font-size: 0.85rem; }
        .btn-blue { background: #0066cc; color: #fff; }
        .btn-amber { background: #e67e22; color: #fff; }
        .btn-green { background: #28a745; color: #fff; text-decoration: none; display: inline-block; }
        input, select { padding: 7px 10px; border: 1px solid #ccc; border-radius: 4px; margin-right: 6px; }
        .log { background: #1e1e1e; color: #9cdcfe; padding: 10px; border-radius: 4px; font-family: monospace; font-size: 0.82rem; }
    </style>
</head>
<body>
<header>
    <div>
        <h2 style="margin:0;">Campus Events Portal</h2>
        <small style="color:#cfd8dc;">${socketStatus}</small>
    </div>
    <div style="display:flex; gap:10px; align-items:center;">
        <form method="post" action="events" style="display:flex; align-items:center;">
            <input type="hidden" name="action" value="login">
            <input type="text" name="username" value="${cookie.lastStudent.value}" placeholder="Your Name" required>
            <button class="btn btn-blue" type="submit">Sign In</button>
        </form>
        <a class="btn btn-green" href="events?action=export">Download CSV</a>
    </div>
</header>

<div class="container">
    <c:if test="${not empty sessionScope.studentName}">
        <p>Welcome, <strong>${sessionScope.studentName}</strong></p>
    </c:if>

    <c:if test="${not empty sessionScope.msg}">
        <div class="msg">${sessionScope.msg}</div>
        <c:remove var="msg" scope="session"/>
    </c:if>

    <c:if test="${not empty sessionScope.threadLogs}">
        <div class="box">
            <strong>Group Booking Log:</strong>
            <div class="log" style="margin-top:8px;">
                <c:forEach var="line" items="${sessionScope.threadLogs}">
                    <div>${line}</div>
                </c:forEach>
            </div>
        </div>
        <c:remove var="threadLogs" scope="session"/>
    </c:if>

    <div class="grid">
        <c:forEach var="ev" items="${events}">
            <div class="card">
                <span class="badge">${ev.category}</span>
                <h3 style="margin:8px 0 4px;">${ev.title}</h3>
                <p style="margin:0 0 12px; color:#555; font-size:0.9rem;">
                    Venue: ${ev.venue} &bull; Seats Left: <strong>${ev.seats}</strong>
                </p>
                <div style="display:flex; gap:8px; flex-wrap:wrap;">
                    <form method="post" action="events">
                        <input type="hidden" name="action" value="book">
                        <input type="hidden" name="eventId" value="${ev.id}">
                        <button class="btn btn-blue" type="submit">Book Seat</button>
                    </form>
                    <form method="post" action="events">
                        <input type="hidden" name="action" value="threads">
                        <input type="hidden" name="eventId" value="${ev.id}">
                        <button class="btn btn-amber" type="submit">Group Book (3)</button>
                    </form>
                </div>
            </div>
        </c:forEach>
    </div>

    <div class="box" style="margin-top:20px;">
        <h3 style="margin-top:0;">Add New Event</h3>
        <form method="post" action="events" style="display:flex; flex-wrap:wrap; gap:8px;">
            <input type="hidden" name="action" value="add">
            <input type="text" name="title" placeholder="Event Title" required>
            <select name="category">
                <option value="Workshop">Workshop</option>
                <option value="Hackathon">Hackathon</option>
                <option value="Seminar">Seminar</option>
            </select>
            <input type="text" name="venue" placeholder="Venue" required>
            <input type="number" name="seats" value="10" min="1" required>
            <button class="btn btn-blue" type="submit">Add Event</button>
        </form>
    </div>
</div>
</body>
</html>
