package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorLogoutServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    private DoctorLogoutServlet servlet;

    @BeforeEach
    void setup() {
        servlet = new DoctorLogoutServlet();
    }

    @Test
    void testDoGet_DoctorLogout() throws ServletException, IOException {
        // Given
        when(req.getSession()).thenReturn(session);
        when(session.removeAttribute(anyString())).thenReturn(null);
        when(session.setAttribute(anyString(), anyString())).thenReturn(null);
        when(resp.sendRedirect(anyString())).thenReturn(null);

        // When
        servlet.doGet(req, resp);

        // Then
        verify(session, times(1)).removeAttribute("doctorObj");
        verify(session, times(1)).setAttribute("successMsg", "Doctor Logout Successfully.");
        verify(resp, times(1)).sendRedirect("doctor_login.jsp");
    }

    @Test
    void testDoGet_NullSession() throws ServletException, IOException {
        // Given
        when(req.getSession()).thenReturn(null);

        // When
        assertThrows(NullPointerException.class, () -> servlet.doGet(req, resp));

        // Then
        verify(session, never()).removeAttribute(anyString());
        verify(session, never()).setAttribute(anyString(), anyString());
        verify(resp, never()).sendRedirect(anyString());
    }

    @Test
    void testDoGet_NullSessionAttribute() throws ServletException, IOException {
        // Given
        when(req.getSession()).thenReturn(session);
        when(session.removeAttribute(anyString())).thenReturn(null);

        // When
        assertThrows(NullPointerException.class, () -> servlet.doGet(req, resp));

        // Then
        verify(session, times(1)).removeAttribute("doctorObj");
        verify(session, never()).setAttribute(anyString(), anyString());
        verify(resp, never()).sendRedirect(anyString());
    }

    @Test
    void testDoGet_NullRedirect() throws ServletException, IOException {
        // Given
        when(req.getSession()).thenReturn(session);
        when(session.removeAttribute(anyString())).thenReturn(null);
        when(session.setAttribute(anyString(), anyString())).thenReturn(null);
        when(resp.sendRedirect(anyString())).thenThrow(new NullPointerException());

        // When
        assertThrows(NullPointerException.class, () -> servlet.doGet(req, resp));

        // Then
        verify(session, times(1)).removeAttribute("doctorObj");
        verify(session, times(1)).setAttribute("successMsg", "Doctor Logout Successfully.");
        verify(resp, times(1)).sendRedirect("doctor_login.jsp");
    }
}