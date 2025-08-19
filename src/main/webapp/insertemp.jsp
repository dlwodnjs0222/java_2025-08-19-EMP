<%@page import="emp.Dao.EmpDAO"%>
<%@page import="emp.Dto.EmpDTO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
	int empno = Integer.parseInt(request.getParameter("empno"));
	String ename = request.getParameter("ename");
	String job = request.getParameter("job");
	int mgr = Integer.parseInt(request.getParameter("mgr"));
	String hiredate = request.getParameter("hiredate");
	int sal = Integer.parseInt(request.getParameter("sal"));
	int comm = Integer.parseInt(request.getParameter("comm"));
	int deptno = Integer.parseInt(request.getParameter("deptno"));
	
	EmpDAO dao = new EmpDAO();
	dao.insertEmp(new EmpDTO(empno, ename, job, mgr, hiredate, sal, comm, deptno));
	response.sendRedirect("emplist.jsp");
%>