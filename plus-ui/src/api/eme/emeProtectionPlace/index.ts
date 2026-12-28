import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeProtectionPlaceVO, EmeProtectionPlaceForm, EmeProtectionPlaceQuery } from '@/api/eme/emeProtectionPlace/types';

/**
 * 查询重点防护目标列表
 * @param query
 * @returns {*}
 */

export const listEmeProtectionPlace = (query?: EmeProtectionPlaceQuery): AxiosPromise<EmeProtectionPlaceVO[]> => {
  return request({
    url: '/eme/emeProtectionPlace/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询重点防护目标详细
 * @param id
 */
export const getEmeProtectionPlace = (id: string | number): AxiosPromise<EmeProtectionPlaceVO> => {
  return request({
    url: '/eme/emeProtectionPlace/' + id,
    method: 'get'
  });
};

/**
 * 新增重点防护目标
 * @param data
 */
export const addEmeProtectionPlace = (data: EmeProtectionPlaceForm) => {
  return request({
    url: '/eme/emeProtectionPlace',
    method: 'post',
    data: data
  });
};

/**
 * 修改重点防护目标
 * @param data
 */
export const updateEmeProtectionPlace = (data: EmeProtectionPlaceForm) => {
  return request({
    url: '/eme/emeProtectionPlace',
    method: 'put',
    data: data
  });
};

/**
 * 删除重点防护目标
 * @param id
 */
export const delEmeProtectionPlace = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeProtectionPlace/' + id,
    method: 'delete'
  });
};
