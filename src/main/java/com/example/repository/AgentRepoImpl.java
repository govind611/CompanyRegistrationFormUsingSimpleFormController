package com.example.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.example.model.Agent;

public class AgentRepoImpl implements AgentRepo {

	// create JdbcTemplate class object 
	private JdbcTemplate jdbcTemplate;	

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public int saveAgent(Agent agent) {
		String sql = "INSERT INTO agents (agent_name, contact_number, email, status, registration_date) VALUES (?, ?, ?, 'A', NOW())";
		Object[] params = new Object[] {
			agent.getAgentName(),
			agent.getContactNumber(),
			agent.getEmail(),
		};
		return jdbcTemplate.update(sql, params);
	}

	@Override
	public List<Agent> findAllAgents() {
		String sql = "SELECT * FROM agents WHERE status = 'A' ORDER BY agent_id DESC";
		return jdbcTemplate.query(sql, new AgentRowMapper());
	}

	private class AgentRowMapper implements RowMapper {
		public Agent mapRow(ResultSet rs, int rowNum) throws SQLException {

			// Create Agent class object
			Agent agent = new Agent();			
			agent.setAgentId(rs.getInt("agent_id"));
			agent.setAgentName(rs.getString("agent_name"));
			agent.setStatus(rs.getString("status"));
			agent.setContactNumber(rs.getString("contact_number"));
			agent.setEmail(rs.getString("email"));
			agent.setRegistrationDate(rs.getDate("registration_date"));
			return agent;
		}
	}

	@Override
	public int updateAgent(Agent agent) {
		String sql = "UPDATE agents SET agent_name=?, contact_number=?, email=?, registration_date=? WHERE agent_id=?";

		Object[] params = new Object[] {
				agent.getAgentName(),
				agent.getContactNumber(),
				agent.getEmail(),
				agent.getRegistrationDate(),
				agent.getAgentId()
			};
		return jdbcTemplate.update(sql, params);
	}

	@Override
	public int deleteAgent(int id) {
		String sql = "UPDATE agents SET status = 'I' WHERE agent_id = ?";
		Object[] params = new Object[] { id };
		return jdbcTemplate.update(sql, params);
	}

	@Override
	public Agent findById(int id) {
		String sql = "SELECT * FROM agents WHERE agent_id = ?";
		Object[] params = new Object[] { id };
		return (Agent) jdbcTemplate.queryForObject(sql, params, new AgentRowMapper());
	}
}