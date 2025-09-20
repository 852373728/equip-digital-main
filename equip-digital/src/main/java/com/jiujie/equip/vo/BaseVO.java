//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.jiujie.equip.vo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;

@JsonIgnoreProperties(
        ignoreUnknown = true
)
public abstract class BaseVO implements Serializable {
    private Integer rowNo;
    private Integer rowState;

    public BaseVO() {
        this.rowState = BaseVO.RowStateEnum.UNCHANGED.getValue();
    }

    public Integer getRowState() {
        return this.rowState;
    }

    public void setRowState(Integer rowState) {
        this.rowState = rowState;
    }

    public Integer getRowNo() {
        return this.rowNo;
    }

    public void setRowNo(Integer rowNo) {
        this.rowNo = rowNo;
    }

    public static enum RowStateEnum {
        UNCHANGED(0),
        ADDED(1),
        DELETED(2),
        MODIFIED(3);

        private int value;

        private RowStateEnum(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }
}
