<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Emp 수정</title>
	</head>
	<body>
	<h2>EMP 수정</h2>
		<form action="updateEmp">
			지원번호: <input type="text" name="empno" value="${dto.empno}"/><br>
			이름: <input type="text" name="ename" value="${dto.ename}"/><br>
			직책: <input type="text" name="job" value="${dto.job}"/><br>
			상관: <input type="text" name="mgr" value="${dto.mgr}"/><br>
			고용일: <input type="text" name="hiredate" value="${dto.hiredate}"/><br>
			월급: <input type="text" name="sal" value="${dto.sal}"/><br>
			성과급: <input type="text" name="comm" value="${dto.comm}"/><br>
			부서번호: <input type="text" name="deptno" value="${dto.deptno}"/><br>
			<input type="submit" value="수정"/>
		</form>
	</body>
</html>