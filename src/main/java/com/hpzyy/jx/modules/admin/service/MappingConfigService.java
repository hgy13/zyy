package com.hpzyy.jx.modules.admin.service;

import com.hpzyy.jx.modules.dto.command.HisDeptMappingUpsertCommand;
import com.hpzyy.jx.modules.dto.query.HisMappingQuery;
import com.hpzyy.jx.modules.dto.query.PageParam;
import com.hpzyy.jx.modules.dto.response.HisDeptMappingDTO;
import com.hpzyy.jx.modules.dto.response.PageResult;

import java.time.LocalDate;

public interface MappingConfigService {
    /**
     * 添加或更新HIS科室映射规则
     * 对应 `his_dept_mapping` 表的增删改
     */
    HisDeptMappingDTO saveHisDeptMapping(HisDeptMappingUpsertCommand command);

    /**
     * 根据HIS编码和类型，查找对应的内部核算部门
     * 【关键】此方法将被“数据导入服务”或“核算引擎”调用，用于收入数据分拨。
     */
    Integer getAccountingDeptIdByHisCode(String hisSystemCode, String mappingType, LocalDate date);

    /**
     * 查询映射列表
     */
    PageResult<HisDeptMappingDTO> queryMappings(HisMappingQuery query, PageParam pageParam);
}