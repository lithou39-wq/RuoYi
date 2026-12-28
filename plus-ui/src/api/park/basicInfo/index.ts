import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { BasicInfoVO, BasicInfoForm, BasicInfoQuery } from '@/api/park/basicInfo/types';

/**
 * 查询园区基础信息列表
 * @param query
 * @returns {*}
 */

export const listBasicInfo = (query?: BasicInfoQuery): AxiosPromise<BasicInfoVO[]> => {
  return request({
    url: '/park/basicInfo/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询园区基础信息详细
 * @param id
 */
export const getBasicInfo = (id: string | number): AxiosPromise<BasicInfoVO> => {
  return request({
    url: '/park/basicInfo/' + id,
    method: 'get'
  });
};

/**
 * 查询园区基础信息详细
 * @param 
 */
export const getAllBasicInfo = (): AxiosPromise<BasicInfoVO> => {
  return request({
    url: '/park/basicInfo/get',
    method: 'get'
  });
};

/**
 * 新增园区基础信息
 * @param data
 */
export const addBasicInfo = (data: BasicInfoForm) => {
  return request({
    url: '/park/basicInfo',
    method: 'post',
    data: data
  });
};

/**
 * 修改园区基础信息
 * @param data
 */
export const updateBasicInfo = (data: BasicInfoForm) => {
  return request({
    url: '/park/basicInfo',
    method: 'put',
    data: data
  });
};

/**
 * 删除园区基础信息
 * @param id
 */
export const delBasicInfo = (id: string | number | Array<string | number>) => {
  return request({
    url: '/park/basicInfo/' + id,
    method: 'delete'
  });
};
