package com.example.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import com.example.model.CompanyRegistration;

public class CompanyRegistrationRepoImpl implements CompanyRegistrationRepo {

	// create JdbcTemplate class object means object variable ka name he jdbcTemplate
	private JdbcTemplate jdbcTemplate;	

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public int saveCompanyRegistration(CompanyRegistration company) {
		String sql = "INSERT INTO company_registrations " + "(company_id, registration_no, company_name, owner_name, gender, contact_number, email,  agent_id, status) " + "VALUES (?,  ?, ?, ?, ?, ?, ?, ?, ?)";

		Object[] args = new Object[] { 
				company.getCompanyId(),
				company.getRegistrationNo(),
				company.getCompanyName(),
				company.getOwnerName(),
				company.getGender(),
				company.getContactNumber(),
				company.getEmail(),
				company.getAgentId(), "A" // Default Status Active
		};

		return jdbcTemplate.update(sql, args);
	}

	@Override
	public int updateCompany(CompanyRegistration company) {
		String sql = "UPDATE company_registrations SET registration_no=?, company_name=?, owner_name=?, " + "gender=?, contact_number=?, email=?,  agent_id=?, status=? " + "WHERE company_id=?";

		Object[] args = new Object[] {
				company.getRegistrationNo(),
				company.getCompanyName(),
				company.getOwnerName(),
				company.getGender(),
				company.getContactNumber(),
				company.getEmail(),
				company.getAgentId(),
				company.getStatus(),
				company.getCompanyId()
			};
		return jdbcTemplate.update(sql, args);
	}

	@Override
	public int deleteCompany(int id) {
		String sql = "DELETE FROM company_registrations WHERE company_id=?";
		return jdbcTemplate.update(sql, new Object[] { id });
	}

	@Override
	public int getNextCompanyId() {
		String sql = "SELECT MAX(company_id) FROM company_registrations";
		try {
			Integer maxId = (Integer) jdbcTemplate.queryForObject(sql, Integer.class);
			return (maxId == null) ? 1 : maxId + 1;
		} catch (EmptyResultDataAccessException e) {
			return 1;
		}
	}

	@Override
	public CompanyRegistration getCompanyById(int id) {
		String sql = "SELECT * FROM company_registrations WHERE company_id=?";
		try {
			return (CompanyRegistration) jdbcTemplate.queryForObject(sql, new Object[] { id }, new RowMapper() {
				@Override
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					return mapCompany(rs);
				}
			});
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public List getAllCompanies() {
		String sql = "SELECT * FROM company_registrations";
		return jdbcTemplate.query(sql, new RowMapper() {
			@Override
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return mapCompany(rs);
			}
		});
	}

	
	private CompanyRegistration mapCompany(ResultSet rs) throws SQLException {
		CompanyRegistration company = new CompanyRegistration();
		company.setCompanyId(rs.getInt("company_id"));
		company.setRegistrationNo(rs.getString("registration_no"));
		company.setCompanyName(rs.getString("company_name"));
		company.setOwnerName(rs.getString("owner_name"));
		company.setGender(rs.getString("gender"));
		company.setContactNumber(rs.getString("contact_number"));
		company.setEmail(rs.getString("email"));
		company.setAgentId(rs.getInt("agent_id"));
		company.setStatus(rs.getString("status"));
		return company;
	}
}