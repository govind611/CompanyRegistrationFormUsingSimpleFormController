package com.example.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import com.example.model.CompanyAddress;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import javax.sql.DataSource;

public class CompanyAddressRepoImpl implements CompanyAddressRepo {

    private JdbcTemplate jdbcTemplate;   
    
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
    public int saveCompanyAddress(CompanyAddress address) {
        String sql = "INSERT INTO company_addresses (address_id, company_id, street_address, city, state, pincode, country) " + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, new Object[] {
            address.getAddressId(),
            address.getCompanyId(),
            address.getStreetAddress(),
            address.getCity(),
            address.getState(),
            address.getPincode(),
            address.getCountry()
        });
    }

    @Override
    public int updateCompanyAddress(CompanyAddress address) {
        String sql = "UPDATE company_addresses SET street_address=?, city=?, state=?, pincode=?, country=? " + "WHERE company_id=?"; // Foreign Key ke adhar par update
        
        return jdbcTemplate.update(sql, new Object[] {
            address.getStreetAddress(),
            address.getCity(),
            address.getState(),
            address.getPincode(),
            address.getCountry(),
            address.getCompanyId()
        });
    }

    @Override
    public int deleteAddressByCompanyId(int companyId) {
        String sql = "DELETE FROM company_addresses WHERE company_id=?";
        // parmeter 'companyId' yaha pas kre
        return jdbcTemplate.update(sql, new Object[] { companyId });
    }

    @Override
    public CompanyAddress getAddressByCompanyId(int companyId) {
        String sql = "SELECT * FROM company_addresses WHERE company_id=?";
        try {
            return (CompanyAddress) jdbcTemplate.queryForObject(sql, new Object[]{companyId}, new RowMapper() {
                @Override
                public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
                    CompanyAddress addr = new CompanyAddress();
                    addr.setAddressId(rs.getInt("address_id"));
                    addr.setCompanyId(rs.getInt("company_id"));
                    addr.setStreetAddress(rs.getString("street_address"));
                    addr.setCity(rs.getString("city"));
                    addr.setState(rs.getString("state"));
                    addr.setPincode(rs.getString("pincode"));
                    addr.setCountry(rs.getString("country"));
                    return addr;
                }
            });
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public int getNextAddressId() {
        String sql = "SELECT MAX(address_id) FROM company_addresses";
        try {
            Integer maxId = (Integer) jdbcTemplate.queryForObject(sql, Integer.class);
            return (maxId == null) ? 1 : maxId + 1;
        } catch (EmptyResultDataAccessException e) {
            return 1;
        }
    }    
}