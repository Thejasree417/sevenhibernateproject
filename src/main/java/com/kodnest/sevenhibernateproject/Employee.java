package com.kodnest.sevenhibernateproject;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int eid;

    @Column
    private String ename;

    @Column
    private String esalary;

    // 🔴 THIS WAS THE PROBLEM — MUST BE @ManyToOne
    @ManyToOne
    @JoinColumn(name = "did", referencedColumnName = "id")
    private Department department;


		/**
		 * 
		 */
		public Employee() {
			// TODO Auto-generated constructor stub
		}

		/**
		 * @param ename
		 * @param esalary
		 */
		public Employee(String ename, String esalary) {
			super();
			this.ename = ename;
			this.esalary = esalary;
		}

		/**
		 * @param ename
		 * @param esalary
		 * @param deparment
		 */
		public Employee(String ename, String esalary, Department deparment) {
			super();
			this.ename = ename;
			this.esalary = esalary;
			this.department = deparment;
		}

		public Employee(int eid, String ename, String esalary, Department deparment) {
			super();
			this.eid = eid;
			this.ename = ename;
			this.esalary = esalary;
			this.department = deparment;
		}

		public int getEid() {
			return eid;
		}

		public void setEid(int eid) {
			this.eid = eid;
		}

		public String getEname() {
			return ename;
		}

		public void setEname(String ename) {
			this.ename = ename;
		}

		public String getEsalary() {
			return esalary;
		}

		public void setEsalary(String esalary) {
			this.esalary = esalary;
		}

		public Department getDeparment() {
			return getDeparment();
		}

		public void setDeparment(Department deparment) {
			this.department = deparment;
		}

		@Override
		public String toString() {
			return "Employee [eid=" + eid + ", ename=" + ename + ", esalary=" + esalary + ", deparment=" + department
					+ "]";
		}

		@Override
		public int hashCode() {
			return Objects.hash(department, eid, ename, esalary);
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Employee other = (Employee) obj;
			return Objects.equals(department, other.department) && eid == other.eid && Objects.equals(ename, other.ename)
					&& Objects.equals(esalary, other.esalary);
		}


		
        
        
}