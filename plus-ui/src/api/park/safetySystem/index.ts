import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { SafetySystemVO, SafetySystemForm, SafetySystemQuery } from '@/api/park/safetySystem/types';

/**
 * 查询园区安全管理体系列表
 * @param query
 * @returns {*}
 */

export const listSafetySystem = (query?: SafetySystemQuery): AxiosPromise<SafetySystemVO[]> => {
  return request({
    url: '/park/safetySystem/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询园区安全管理体系详细
 * @param id
 */
export const getSafetySystem = (id: string | number): AxiosPromise<SafetySystemVO> => {
  return request({
    url: '/park/safetySystem/' + id,
    method: 'get'
  });
};

/**
 * 新增园区安全管理体系
 * @param data
 */
export const addSafetySystem = (data: SafetySystemForm) => {
  return request({
    url: '/park/safetySystem',
    method: 'post',
    data: data
  });
};

/**
 * 修改园区安全管理体系
 * @param data
 */
export const updateSafetySystem = (data: SafetySystemForm) => {
  return request({
    url: '/park/safetySystem',
    method: 'put',
    data: data
  });
};

/**
 * 删除园区安全管理体系
 * @param id
 */
export const delSafetySystem = (id: string | number | Array<string | number>) => {
  return request({
    url: '/park/safetySystem/' + id,
    method: 'delete'
  });
};
