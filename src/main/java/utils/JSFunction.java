package utils;

import java.io.PrintWriter;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.jsp.JspWriter;

public class JSFunction {
	// 알림창 생성 및 url 이동
	public static void alertLocation(String msg, String url, JspWriter out) {
		try {
			String script = ""
					+ "<script>"
					+ "	alert('" + msg +  "');"
					+ "	location.href='" + url + "';"
					+ "</script>"; 
			out.println(script); // 스크립트 실행
		} catch(Exception e) {
		}
	}
	
	public static void alertLocation(HttpServletResponse resp, String msg, String url) {
        try {
            resp.setContentType("text/html;charset=UTF-8");
            PrintWriter writer = resp.getWriter();
            String script = "<script>"
                          + "    alert('" + msg + "');"
                          + "    location.href='" + url + "';"
                          + "</script>";
            writer.print(script);
        }
        catch (Exception e) {}
    }
	
	// 알림창 생성 및 뒤로 이동
	public static void alertBack(String msg, JspWriter out) {
		try {
			String script = ""
					+ "<script>"
					+ "	alert('" + msg +  "');"
					+ "	history.back();"
					+ "</script>"; 
			out.println(script); // 스크립트 실행
		} catch(Exception e) {
		}
	}
	
	public static void alertBack(HttpServletResponse resp, String msg) {
        try {
            resp.setContentType("text/html;charset=UTF-8");
            PrintWriter writer = resp.getWriter();
            String script = ""
					+ "<script>"
					+ "	alert('" + msg +  "');"
					+ "	history.back();"
					+ "</script>"; 
            writer.print(script);
        }
        catch (Exception e) {}
    }
}
