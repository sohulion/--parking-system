package com.cf.ucenter.dao.mapper;



import org.apache.ibatis.annotations.Insert;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ucenter.domain.CfUserSource;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfUserSourceMapper extends BaseMapper<CfUserSource> {

    /**
     * 批量插入
     * @param list
     * @return
     */
    @Insert(value = """
<script>

    insert into cf_user_source (id, source_id, source_type,
      uid, allow_edit, allow_delete,
      creater_id)
    values
    <foreach collection="list" item="it" separator=",">
      (#{it.id,jdbcType=VARCHAR}, #{it.sourceId,jdbcType=VARCHAR}, #{it.sourceType,jdbcType=VARCHAR},
      #{it.uid,jdbcType=VARCHAR}, #{it.allowEdit,jdbcType=TINYINT}, #{it.allowDelete,jdbcType=TINYINT},
      #{it.createrId,jdbcType=VARCHAR})
    </foreach>
  
</script>
    """)
    int batchInsert(@Param("list") List<CfUserSource> list);
}