package com.cf.ad.dao.mapper;



import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ad.domain.CfAdLinks;
import com.cf.ad.domain.request.AdCounts;
import com.cf.ad.domain.request.CfAdLinksQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfAdLinksMapper extends BaseMapper<CfAdLinks> {

    /**
     * 批量插入
     * @param cfAdLinksList
     * @return
     */
    @Insert(value = """
<script>

    insert into cf_ad_links
    (id,ad_id,scenes,platform,carrier_id,sort_index,start_time,end_time,show_counts,click_counts,create_time)
    values
    <foreach collection="list" item="item" index="index" separator=",">
      (#{item.id},#{item.adId},#{item.scenes},#{item.platform},#{item.carrierId},#{item.sortIndex},#{item.startTime},#{item.endTime},#{item.showCounts},#{item.clickCounts},#{item.createTime})
    </foreach>
  
</script>
    """)
    int batchInsert(List<CfAdLinks> cfAdLinksList);

    @Select(value = """
<script>

    select
     lk.id link_id,ad.id ad_id,ad.title ad_title,ad.subtitle ad_subtitle,ad.cover ad_cover,ad.material_type ad_material_type,ad.source_address ad_source_address
    from cf_ad_links lk left join cf_ad ad on(lk.ad_id=ad.id)
    <trim prefix="where" prefixOverrides="and">
      <if test="id!=null">
        and lk.id = #{id,jdbcType=VARCHAR}
      </if>
      <if test="adId!=null">
        and lk.ad_id = #{adId,jdbcType=VARCHAR}
      </if>
      <if test="scenes!=null">
        and lk.scenes = #{scenes,jdbcType=VARCHAR}
      </if>
      <if test="platform!=null">
        and lk.platform = #{platform,jdbcType=VARCHAR}
      </if>
      <if test="carrierId!=null">
        and lk.carrier_id like #{carrierId,jdbcType=VARCHAR}
      </if>
      <if test="minStartTime!=null">
        and lk.start_time <![CDATA[ >= ]]> #{minStartTime,jdbcType=BIGINT}
      </if>
      <if test="maxStartTime!=null">
        and lk.start_time <![CDATA[ <= ]]> #{maxStartTime,jdbcType=BIGINT}
      </if>
      <if test="minEndTime!=null">
        and lk.end_time <![CDATA[ >= ]]> #{minEndTime,jdbcType=BIGINT}
      </if>
      <if test="maxEndTime!=null">
        and lk.end_time <![CDATA[ <= ]]> #{maxEndTime,jdbcType=BIGINT}
      </if>
    </trim>
    <if test="orderBy != null" >
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page != null and size != null" >
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.ad.dao.mapper.CfAdLinksMapper.ContainAdMap")

    List<CfAdLinks> selectContainAdByQuery(CfAdLinksQuery cfAdLinksQuery);

    /**
     * 广告统计
     * @param adCounts
     * @return
     */
    @Update(value = """
<script>

    update cf_ad_links
    set
    <if test="field=='show_counts'" >
      show_counts = show_counts+1
    </if>
    <if test="field=='click_counts'" >
      click_counts = click_counts+1
    </if>
    where id = #{id,jdbcType=VARCHAR}
  
</script>
    """)
    Integer adCounts(AdCounts adCounts);
}