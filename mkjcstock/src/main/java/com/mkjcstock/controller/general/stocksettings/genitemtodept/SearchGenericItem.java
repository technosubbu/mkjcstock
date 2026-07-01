package com.mkjcstock.controller.general.stocksettings.genitemtodept;

import com.google.gson.Gson;

import com.mkjcstock.bean.general.stocksettings.assignitemtodepartment.AssignGenItemtoDeptBean;
import com.mkjcstock.service.general.stocksettings.assigngenitemtodept.AssignGenItemDeptService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/SearchGenericItem")
public class SearchGenericItem extends HttpServlet {
   
	private static final long serialVersionUID = 1L;
	private final AssignGenItemDeptService service = new AssignGenItemDeptService();
	private final Gson gson = new Gson();
    
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        		
		String genitemname=req.getParameter("genitemname");
		String depid=req.getParameter("getdepid");
		
        List<AssignGenItemtoDeptBean> list = service.searchGenItems(genitemname,depid);
        resp.setContentType("application/json;charset=UTF-8");
        gson.toJson(list, resp.getWriter());
    }
}

