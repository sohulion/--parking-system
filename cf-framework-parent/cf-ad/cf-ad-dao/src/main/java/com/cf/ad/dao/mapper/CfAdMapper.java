package com.cf.ad.dao.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.ad.domain.CfAd;
import com.cf.ad.domain.request.AdCounts;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfAdMapper extends BaseMapper<CfAd> {

    /**
     * 广告统计
     * @param adCounts
     * @return
     */
    Integer adCounts(AdCounts adCounts);
}