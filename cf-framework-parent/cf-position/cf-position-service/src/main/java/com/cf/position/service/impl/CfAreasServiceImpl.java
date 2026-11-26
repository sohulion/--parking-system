package com.cf.position.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.position.dao.mapper.CfAreasMapper;
import com.cf.position.domain.CfAreas;
import com.cf.position.service.CfAreasService;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * 地区管理
 *
 * @ClassName CfAreasServiceImpl
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@DubboService(version = "1.0.0", loadbalance = "roundrobin")
public class CfAreasServiceImpl implements CfAreasService {
    @Autowired
    private CfAreasMapper cfAreasMapper;

    @Override
    public List<CfAreas> selectAll(Boolean recursive) {

        List<CfAreas> cfAreas = null;
        if(!recursive){
            QueryWrapper<CfAreas> cfAreasExample = Wrappers.query();
            cfAreas = cfAreasMapper.selectList(cfAreasExample);
        }else{
            int maxLevelType = cfAreasMapper.getMaxLevelType();
            cfAreas = selectByLevelAndParentId(0, "0", maxLevelType, true);
        }
        return cfAreas;
    }

    @Override
    public List<CfAreas> selectByLevelAndParentId(Integer level, String parentId, Integer maxLevel, boolean loop) {
        QueryWrapper<CfAreas> cfAreasExample = Wrappers.query();
        QueryWrapper<CfAreas> criteria = cfAreasExample;
        criteria.eq("level_type", level);
        if(StringUtils.isNotEmpty(parentId)){
            criteria.eq("parent_id", parentId);
        }
        List<CfAreas> cfAreas = cfAreasMapper.selectList(cfAreasExample);
        if(loop && cfAreas!=null && cfAreas.size()>0 && cfAreas.get(0).getLevelType()<maxLevel){
            for (CfAreas cfArea: cfAreas){
                cfArea.setChildren(selectByLevelAndParentId(cfArea.getLevelType()+1, cfArea.getId(), maxLevel, loop));
            }
        }
        return cfAreas;
    }
}
