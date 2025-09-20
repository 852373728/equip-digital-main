package com.jiujie.equip.vo.sys;

import com.jiujie.equip.vo.BaseVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class CodeVO extends BaseVO implements Serializable {
    private static final long serialVersionUID = 1L;


    private String id;

    @Schema(description = "字典分类代码，如产品类型代码PRODUCT_TYPE")
    private String typeCode;

    @Schema(description = "字典分类名称，如产品类型")
    private String typeName;

    @Schema(description = "列表的中文值，如贷款")
    private String configName;

    @Schema(description = "列表值的编码，如LB")
    private String configCode;

    @Schema(description = "列表中显示的顺序号，如1,2,3")
    private Short indexNo;

    @Schema(description = "描述或备注信息")
    private String remark;

    @Schema(description = "创建人id")
    private String createUserId;

    @Schema(description = "创建日期")
    private Date createTs;

    @Schema(description = "更新人id")
    private String updateUserId;

    @Schema(description = "更新日期")
    private Date updateTs;

    @Schema(description = "是否默认（如默认选中、默认展示等）：0-否 1-是")
    private String isDefault;

    @Schema(description = "父编码")
    private String parentCode;
}
