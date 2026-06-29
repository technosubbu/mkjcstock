package com.samridhi.controller.students.concessionfee;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import com.samridhi.bean.students.feeconcession.StudentFeeConcessionBean;
import com.samridhi.service.students.feeconcession.StudentFeeConcessionService;

@WebServlet("/GetConcessionFeeDetailsBasedonParameter")
public class GetConcessionFeeDetailsBasedonParameter extends HttpServlet {

    private static final long serialVersionUID = 1L;
    final static Logger log = Logger.getLogger(GetConcessionFeeDetailsBasedonParameter.class);

    private StudentFeeConcessionService service = new StudentFeeConcessionService();

    private static final String JSP_PATH = "/WEB-INF/portal/addfeeconcession.jsp";

    public GetConcessionFeeDetailsBasedonParameter() {
        super();
    }
  
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            		throws IOException {

    	String setclaid = request.getParameter("setclaid");

    	StudentFeeConcessionBean bean =
   new StudentFeeConcessionBean();
    	bean.setSetclaid(setclaid);

    	List<StudentFeeConcessionBean> list =
   service.getAllStudentsFeeConcessionDetails(bean);

    	response.setContentType("text/html");
    	PrintWriter out = response.getWriter();

    	if (list == null || list.isEmpty()) {
    		out.println("<tr><td colspan='5' class='text-center text-danger'>No Records Found</td></tr>");
    		return;
    	}

    	int i = 1;
    	for (StudentFeeConcessionBean sb : list) {
    		out.println("<tr>");
    		out.println("<td>" + (i++) + "</td>");
    		out.println("<td>" + sb.getAcademicyear() + " -- " + sb.getBaseclassname() + "</td>");
    		

    		out.println("<td>" + sb.getRollno() + "</td>");
    		out.println("<td>" + sb.getStudentname() + "</td>");
    		out.println(
    			    "<td class='pop'>" +
    			        "<img src='" + request.getContextPath() +
    			        "/StudentImageDelivery?rollno=" + sb.getRollno() +
    			        "&file=" + sb.getPhoto() + "'" +
    			        " id='" + sb.getStudid() + "'" +
    			        " alt='Photo Not Available'" +
    			        " title='student Photo'" +
    			        " width='100px' height='100px'>" +
    			    "</td>"
    			);

    		out.println("<td>" + sb.getConcessionamt() + "</td>");
    		
    		out.println(
    			    "<td>" +
    			        "<button class='btn btn-warning' data-id='" + sb.getFeconid() + "'" +
    			        " onclick='deletetuifeesetup(this)'>" +
    			            "<i class='fas fa-times'></i> delete" +
    			        "</button>" +
    			    "</td>"
    			);

    		out.println("</tr>");
    	}
    }
	}
