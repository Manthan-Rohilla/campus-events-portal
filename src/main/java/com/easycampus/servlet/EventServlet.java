package com.easycampus.servlet;

import com.easycampus.db.EventDAO;
import com.easycampus.model.Event;
import com.easycampus.network.SimpleNetAndFile;
import com.easycampus.service.BookingService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

/**
 * Main Servlet handling GET and POST requests for campus events.
 */
@WebServlet(name = "EventServlet", urlPatterns = {"/events"})
public class EventServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("export".equals(action)) {
            List<Event> events = EventDAO.getAllEvents();
            String csv = SimpleNetAndFile.exportCsv(events);
            resp.setContentType("text/csv");
            resp.setHeader("Content-Disposition", "attachment; filename=\"events.csv\"");
            resp.getWriter().write(csv);
            return;
        }

        req.setAttribute("events", EventDAO.getAllEvents());
        req.setAttribute("socketStatus", SimpleNetAndFile.checkSocketHealth());
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession session = req.getSession(true);

        if ("login".equals(action)) {
            String user = req.getParameter("username");
            session.setAttribute("studentName", user);
            Cookie c = new Cookie("lastStudent", user);
            c.setMaxAge(60 * 60 * 24);
            resp.addCookie(c);
            session.setAttribute("msg", "Logged in as " + user + " (HttpSession + Cookie saved)");
        } else if ("book".equals(action)) {
            int eventId = Integer.parseInt(req.getParameter("eventId"));
            String name = (String) session.getAttribute("studentName");
            if (name == null || name.isBlank()) name = "Guest Student";
            String result = BookingService.bookSeat(eventId, name);
            session.setAttribute("msg", result);
        } else if ("threads".equals(action)) {
            int eventId = Integer.parseInt(req.getParameter("eventId"));
            List<String> logs = BookingService.runThreeThreadsDemo(eventId);
            session.setAttribute("threadLogs", logs);
            session.setAttribute("msg", "3 Threads ran simultaneously using synchronized!");
        } else if ("add".equals(action)) {
            String title = req.getParameter("title");
            String category = req.getParameter("category");
            String venue = req.getParameter("venue");
            int seats = Integer.parseInt(req.getParameter("seats"));
            EventDAO.addEvent(title, category, venue, seats);
            session.setAttribute("msg", "Added event: " + title);
        }

        resp.sendRedirect(req.getContextPath() + "/events");
    }
}
