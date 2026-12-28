import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeExpertVO, EmeExpertForm, EmeExpertQuery } from '@/api/eme/emeExpert/types';

/**
 * 查询应急专家列表
 * @param query
 * @returns {*}
 */

export const listEmeExpert = (query?: EmeExpertQuery): AxiosPromise<EmeExpertVO[]> => {
  return request({
    url: '/eme/emeExpert/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询应急专家详细
 * @param id
 */
export const getEmeExpert = (id: string | number): AxiosPromise<EmeExpertVO> => {
  return request({
    url: '/eme/emeExpert/' + id,
    method: 'get'
  });
};

/**
 * 新增应急专家
 * @param data
 */
export const addEmeExpert = (data: EmeExpertForm) => {
  return request({
    url: '/eme/emeExpert',
    method: 'post',
    data: data
  });
};

/**
 * 修改应急专家
 * @param data
 */
export const updateEmeExpert = (data: EmeExpertForm) => {
  return request({
    url: '/eme/emeExpert',
    method: 'put',
    data: data
  });
};

/**
 * 删除应急专家
 * @param id
 */
export const delEmeExpert = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeExpert/' + id,
    method: 'delete'
  });
};
