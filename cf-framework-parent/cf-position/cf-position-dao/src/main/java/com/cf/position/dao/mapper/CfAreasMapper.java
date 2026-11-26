package com.cf.position.dao.mapper;



import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.position.domain.CfAreas;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfAreasMapper extends BaseMapper<CfAreas> {

    @Select(value = """
    select max(level_type) from cf_areas
  

    """)

    int getMaxLevelType();
}