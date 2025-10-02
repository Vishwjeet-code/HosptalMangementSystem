package com.vishwjeet.com.HospitalManagement.Dto;

import com.vishwjeet.com.HospitalManagement.TypeBlood.BloodTypes;

public class bloodGroupCountResponseEntity {
    private BloodTypes bloodgroup;
    private  Long Count;

    public bloodGroupCountResponseEntity() {
    }

    public bloodGroupCountResponseEntity(BloodTypes bloodgroup, Long count) {
        this.bloodgroup = bloodgroup;
        Count = count;
    }

    public BloodTypes getBloodgroup() {
        return bloodgroup;
    }

    public void setBloodgroup(BloodTypes bloodgroup) {
        this.bloodgroup = bloodgroup;
    }

    public Long getCount() {
        return Count;
    }

    public void setCount(Long count) {
        Count = count;
    }

    @Override
    public String toString() {
        return "bloodGroupCountResponseEntity{" +
                "bloodgroup=" + bloodgroup +
                ", Count=" + Count +
                '}';
    }
}
