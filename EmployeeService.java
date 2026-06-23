package in.kce.service;

import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.dao.EmployeeDAO;

public class EmployeeService {

    EmployeeDAO empdao = new EmployeeDAO();

    public boolean saveEmployee(int empId, String empName, String desig) {
        Employee emp = new Employee();
        emp.setEmpId(empId);
        emp.setEmpName(empName);
        emp.setDesignation(desig);

        boolean result = empdao.saveEmployee(emp);
        return result;
    }

    public boolean updateEmployee(int empId, String empName, String desig) {
        Employee emp = new Employee();
        emp.setEmpId(empId);
        emp.setEmpName(empName);
        emp.setDesignation(desig);

        boolean result = empdao.updateEmployee(emp);
        return result;
    }

    public boolean deleteEmployee(int empId) {
        boolean result = empdao.deleteEmployee(empId);
        return result;
    }

    public Employee getEmployee(int empId) {
        return empdao.getEmployee(empId);
    }

    public ArrayList<Employee> getAllEmployees() {
        return empdao.getAllEmployees();
    }
}