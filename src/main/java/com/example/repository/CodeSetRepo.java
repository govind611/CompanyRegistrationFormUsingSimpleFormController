package com.example.repository;

import java.util.List;
import com.example.model.CodeSet;

public interface CodeSetRepo {
    List<CodeSet> findByCodesetId(String codeSetId);
    List<CodeSet> findByParentCode(String parentCode);
    // JS filter ke liye saara data ek saath lane ka method
    List<CodeSet> findAllByCodesetId(String codeSetId);
}