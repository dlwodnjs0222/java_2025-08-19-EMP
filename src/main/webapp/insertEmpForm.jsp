<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Emp 추가</title>
	</head>
	<body>
	<h2>EMP 추가</h2>
		<form action="insertEmp" method="post">
			지원번호: <input type="text" name="empno" value="${dao.empno}"/><br>
			이름: <input type="text" name="ename" value="${dao.ename}"/><br>
			직책: <input type="text" name="job" value="${dao.job}"/><br>
			상관: <input type="text" name="mgr" value="${dao.mgr}"/><br>
			고용일: <input type="text" name="hiredate" value="${dao.hiredate}"/><br>
			월급: <input type="text" name="sal" value="${dao.sal}"/><br>
			성과급: <input type="text" name="comm" value="${dao.comm}"/><br>
			부서번호: <input type="text" name="deptno" value="${dao.deptno}"/><br>
			<input type="submit" value="추가"/>
		</form>
	</body>
</html>