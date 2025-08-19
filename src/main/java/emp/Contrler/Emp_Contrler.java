package emp.Contrler;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import emp.Dao.EmpDAO;
import emp.Dto.EmpDTO;

@WebServlet("/")
public class Emp_Contrler extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Emp_Contrler() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String view = null;
		String uri = request.getRequestURI();
		String conpath = request.getContextPath();
		String con = uri.substring(conpath.length());
		
		if(con.equals("/") || con.equals("/emplist")) {
			EmpDAO dao = new EmpDAO();
			List<EmpDTO> list = dao.selectempList();
			request.setAttribute("list", list);
			view = "emplist.jsp";
			
		} else if (con.equals("/insertEmpForm")) {
			view = "redirect:insertEmpForm.jsp";
			
		}else if (con.equals("/insertEmp")) {
			request.setCharacterEncoding("UTF-8");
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
			view = "redirect:emplist";
					
		} else if (con.equals("/updateEmpForm")) {
			int empno = Integer.parseInt(request.getParameter("empno"));
			EmpDAO dao = new EmpDAO();
			EmpDTO dto = dao.selectempOne(empno);
			request.setAttribute("dto", dto);
			view = "updateEmpForm.jsp";
			
		}else if (con.equals("/updateEmp")) {
			int empno = Integer.parseInt(request.getParameter("empno"));
			String ename = request.getParameter("ename");
			String job = request.getParameter("job");
			int mgr = Integer.parseInt(request.getParameter("mgr"));
			String hiredate = request.getParameter("hiredate");
			int sal = Integer.parseInt(request.getParameter("sal"));
			int comm = Integer.parseInt(request.getParameter("comm"));
			int deptno = Integer.parseInt(request.getParameter("deptno"));
			
			EmpDAO dao = new EmpDAO();
			dao.updateEmp(new EmpDTO(empno, ename, job, mgr, hiredate, sal, comm, deptno));
			view = "redirect:emplist";
			
		}else if (con.equals("/deleteEmp")) {
			int empno = Integer.parseInt(request.getParameter("empno"));
			EmpDAO dao = new EmpDAO();
			dao.deleteEmp(empno);
			view = "redirect:emplist";
		}
		
		
		if(view.startsWith("redirect:")) {
			response.sendRedirect(view.substring(9));
		} else {
			request.getRequestDispatcher(view).forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
