package emp.Dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import emp.Dto.EmpDTO;

public class EmpDAO {
	private Connection getConnection() throws ClassNotFoundException, SQLException {  // DBMS 접속
		Class.forName("oracle.jdbc.driver.OracleDriver");
	    Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1522:xe", "scott", "tiger");
		return conn;
	}
	
	public List<EmpDTO> selectempList(){
		List<EmpDTO> list = new ArrayList<EmpDTO>();
		EmpDTO emp = null;
		PreparedStatement stmt = null;
		Connection conn = null;
		ResultSet rs = null;
		
		try {
			conn = getConnection();
			stmt = conn.prepareStatement("select empno, ename, job, mgr, to_char(hiredate, 'YYYY-MM-DD') as hiredate, sal, comm, deptno from emp");
			rs = stmt.executeQuery();
			
			while (rs.next()) {
				int empno = rs.getInt("empno");
				String ename = rs.getString("ename");
				String job = rs.getString("job");
				int mgr = rs.getInt("mgr");
				String hiredate = rs.getString("hiredate");
				int sal = rs.getInt("sal");
				int comm = rs.getInt("comm");
				int deptno = rs.getInt("deptno");
				emp = new EmpDTO(empno, ename, job, mgr, hiredate, sal, comm, deptno);
				list.add(emp);
				
			}
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		}catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		}finally {
			try {
				if(rs != null) rs.close();
				if(conn != null) conn.close();
				if(stmt != null) stmt.close();
			} catch (SQLException e) {
				System.out.println("리소스를 닫는 중 오류 발생: " + e.getMessage());
			}
		}
		return list;
	}
	
	public EmpDTO selectempOne(int empnos) {
		EmpDTO emp = null;
		PreparedStatement stmt = null;
		Connection conn = null;
		ResultSet rs = null;
		try {
			conn = getConnection();
			stmt = conn.prepareStatement("select empno, ename, job, mgr, to_char(hiredate, 'YYYY-MM-DD') as hiredate, sal, comm, deptno from emp where empno = ?");
			stmt.setInt(1, empnos);
			rs = stmt.executeQuery();
			
			if (rs.next()) {
				int empno = rs.getInt("empno");
				String ename = rs.getString("ename");
				String job = rs.getString("job");
				int mgr = rs.getInt("mgr");
				String hiredate = rs.getString("hiredate");
				int sal = rs.getInt("sal");
				int comm = rs.getInt("comm");
				int deptno = rs.getInt("deptno");
				emp = new EmpDTO(empno, ename, job, mgr, hiredate, sal, comm, deptno);
				
			}
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		}catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		}finally {
			try {
				if(rs != null) rs.close();
				if(conn != null) conn.close();
				if(stmt != null) stmt.close();
			} catch (SQLException e) {
				System.out.println("리소스를 닫는 중 오류 발생: " + e.getMessage());
			}
		}
		return emp;
	}
	
	public void insertEmp(EmpDTO emp) {
		PreparedStatement stmt = null;
		Connection conn = null;
		try {
			conn = getConnection();
			stmt = conn.prepareStatement("insert into emp(empno, ename, job, mgr, hiredate, sal, comm, deptno) values (?, ?, ?, ?, ?, ?, ?, ?)");
			
			stmt.setInt(1, emp.getEmpno());
			stmt.setString(2, emp.getEname());
			stmt.setString(3, emp.getJob());
			stmt.setInt(4, emp.getMgr());
			stmt.setString(5, emp.getHiredate());
			stmt.setInt(6, emp.getSal());
			stmt.setInt(7, emp.getComm());
			stmt.setInt(8, emp.getDeptno());
			
			stmt.executeUpdate();
			
			
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		}catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		}finally {
			try {
				if(conn != null) conn.close();
				if(stmt != null) stmt.close();
			} catch (SQLException e) {
				System.out.println("리소스를 닫는 중 오류 발생: " + e.getMessage());
			}
		}
	}
	
	public void updateEmp(EmpDTO emp) {
		PreparedStatement stmt = null;
		Connection conn = null;
		try {
			conn = getConnection();
			stmt = conn.prepareStatement("update emp set ename = ?, job = ?, mgr = ?, hiredate = ?, sal = ?, comm = ?, deptno = ? where empno = ?");
			
			stmt.setString(1, emp.getEname());
			stmt.setString(2, emp.getJob());
			stmt.setInt(3, emp.getMgr());
			stmt.setString(4, emp.getHiredate());
			stmt.setInt(5, emp.getSal());
			stmt.setInt(6, emp.getComm());
			stmt.setInt(7, emp.getDeptno());
			stmt.setInt(8, emp.getEmpno());
			
			stmt.executeUpdate();
			
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		}catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		}finally {
			try {
				if(conn != null) conn.close();
				if(stmt != null) stmt.close();
			} catch (SQLException e) {
				System.out.println("리소스를 닫는 중 오류 발생: " + e.getMessage());
			}
		}
	}
	
	public void deleteEmp(int empno) {
		PreparedStatement stmt = null;
		Connection conn = null;
		
		try {
			conn = getConnection();
			stmt = conn.prepareStatement("delete from emp where empno = ?");		
			
			stmt.setInt(1, empno);
			stmt.executeUpdate();
			
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		}catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		}finally {
			try {
				if(conn != null) conn.close();
				if(stmt != null) stmt.close();
			} catch (SQLException e) {
				System.out.println("리소스를 닫는 중 오류 발생: " + e.getMessage());
			}
		}
	}
}
