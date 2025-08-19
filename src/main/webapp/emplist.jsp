<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Eep 리스트</title>
		<style type="text/css">
			table, tr, td {
				border: 1px solid #ccc;
				border-collapse: collapse;
			}
	
			tr, td {padding: 10px 20px;}
		</style>
	</head>
	<body>
	<h2>EMP 메인</h2>
		<table>
			<c:forEach var="emp" items="${list }">
				<tr>
					<td><a href="updateEmpForm?empno=${emp.empno }">${emp.empno }</a></td>
					<td>${emp.ename }</td>
					<td>${emp.job }</td>
					<td>${emp.mgr }</td>
					<td>${emp.hiredate }</td>
					<td>${emp.sal }</td>
					<td>${emp.comm }</td>
					<td>${emp.deptno }</td>
					<td><button type="button" onclick="location.href='deleteEmp?empno=${emp.empno }' ">직원 삭재</button></td>
				</tr>
			</c:forEach>
		</table>
		<br>
		<button type="button" onclick="location.href='insertEmpForm' ">직원 추가</button>
	</body>
</html>