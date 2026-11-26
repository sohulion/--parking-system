package com.cf.ucenter.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.ucenter.dao.mapper.CfThirdPartyPlatformApplicationMapper;
import com.cf.ucenter.domain.CfThirdPartyPlatformApplication;
import com.cf.ucenter.request.CfThirdPartyPlatformApplicationQuery;
import com.cf.ucenter.service.CfThirdPartyPlatformApplicationService;
import com.github.pagehelper.PageHelper;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfThirdPartyPlatformApplicationServiceImpl implements CfThirdPartyPlatformApplicationService {

    @Autowired
    private CfThirdPartyPlatformApplicationMapper cfThirdPartyPlatformApplicationMapper;

    @Override
    public CfThirdPartyPlatformApplication add(CfThirdPartyPlatformApplication cfThirdPartyPlatformApplication) {
        cfThirdPartyPlatformApplicationMapper.insert(cfThirdPartyPlatformApplication);
        return cfThirdPartyPlatformApplication;
    }

    @Override
    public CfThirdPartyPlatformApplication update(CfThirdPartyPlatformApplication cfThirdPartyPlatformApplication) {
        cfThirdPartyPlatformApplicationMapper.updateById(cfThirdPartyPlatformApplication);
        return cfThirdPartyPlatformApplication;
    }

    @Override
    public Integer delete(String appid) {
        return cfThirdPartyPlatformApplicationMapper.deleteById(appid);
    }

    @Override
    public CfThirdPartyPlatformApplication findByAppId(String appid) {
        return cfThirdPartyPlatformApplicationMapper.selectById(appid);
    }

    @Override
    public CfThirdPartyPlatformApplication findByAppId(String appid, boolean expectEmpy) {
        CfThirdPartyPlatformApplication cfThirdPartyPlatformApplication = findByAppId(appid);
        if(expectEmpy && cfThirdPartyPlatformApplication!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpy && cfThirdPartyPlatformApplication==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfThirdPartyPlatformApplication;
    }

    @Override
    public List<CfThirdPartyPlatformApplication> getListByQuery(CfThirdPartyPlatformApplicationQuery cfThirdPartyPlatformApplicationQuery) {
        return cfThirdPartyPlatformApplicationMapper.selectList(getExampleByQuery(cfThirdPartyPlatformApplicationQuery));
    }

    @Override
    public Integer countByQuery(CfThirdPartyPlatformApplicationQuery cfThirdPartyPlatformApplicationQuery) {
        cfThirdPartyPlatformApplicationQuery.setPage(null);
        return cfThirdPartyPlatformApplicationMapper.selectCount(getExampleByQuery(cfThirdPartyPlatformApplicationQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfThirdPartyPlatformApplication> getExampleByQuery(CfThirdPartyPlatformApplicationQuery cfThirdPartyPlatformApplicationQuery) {
        QueryWrapper<CfThirdPartyPlatformApplication> cfThirdPartyPlatformApplicationExample = Wrappers.query();
        if(cfThirdPartyPlatformApplicationQuery.getPage()!=null && cfThirdPartyPlatformApplicationQuery.getSize()!=null){
            PageHelper.startPage(cfThirdPartyPlatformApplicationQuery.getPage(), cfThirdPartyPlatformApplicationQuery.getSize());
        }
        return cfThirdPartyPlatformApplicationExample;
    }
}
