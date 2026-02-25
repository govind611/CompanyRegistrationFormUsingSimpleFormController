package com.example.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import com.example.model.CodeSet;

public class CodeSetRepoImpl implements CodeSetRepo {

	private JdbcTemplate jdbcTemplate;

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public List<CodeSet> findByCodesetId(String codeSetId) {
		String sql = "SELECT CODE_VALUE, CODE_DESCRIPTION, PARENT FROM CODE_SET WHERE CODESET_ID = ? AND PARENT IS NULL ORDER BY CODE_DESCRIPTION";
		return jdbcTemplate.query(sql, new Object[] { codeSetId }, new CodeSetRowMapper());
	}

	@Override
	public List<CodeSet> findByParentCode(String parentCode) {
		String sql = "SELECT CODE_VALUE, CODE_DESCRIPTION, PARENT FROM CODE_SET WHERE PARENT = ? ORDER BY CODE_DESCRIPTION";
		return jdbcTemplate.query(sql, new Object[] { parentCode }, new CodeSetRowMapper());
	}

	public List<CodeSet> findAllByCodesetId(String codeSetId) {
		// Is query mein PARENT filter nahi hona chahiye
		String sql = "SELECT CODE_VALUE, CODE_DESCRIPTION, PARENT FROM CODE_SET WHERE CODESET_ID = ? ORDER BY CODE_DESCRIPTION";
		return jdbcTemplate.query(sql, new Object[] { codeSetId }, new CodeSetRowMapper());
	}

	private static class CodeSetRowMapper implements RowMapper {
		public CodeSet mapRow(ResultSet rs, int rowNum) throws SQLException {

			// Create CodeSet class object
			CodeSet codeSet = new CodeSet();
			codeSet.setCodeValue(rs.getString("CODE_VALUE"));
			codeSet.setCodeDescription(rs.getString("CODE_DESCRIPTION"));
			codeSet.setParent(rs.getString("PARENT"));
			return codeSet;
		}
	}
}