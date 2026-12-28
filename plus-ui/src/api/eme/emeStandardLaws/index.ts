import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeStandardLawsVO, EmeStandardLawsForm, EmeStandardLawsQuery } from '@/api/eme/emeStandardLaws/types';

/**
 * 查询法律法规列表
 * @param query
 * @returns {*}
 */

export const listEmeStandardLaws = (query?: EmeStandardLawsQuery): AxiosPromise<EmeStandardLawsVO[]> => {
  return request({
    url: '/eme/emeStandardLaws/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询法律法规详细
 * @param id
 */
export const getEmeStandardLaws = (id: string | number): AxiosPromise<EmeStandardLawsVO> => {
  return request({
    url: '/eme/emeStandardLaws/' + id,
    method: 'get'
  });
};

/**
 * 新增法律法规
 * @param data
 */
export const addEmeStandardLaws = (data: EmeStandardLawsForm) => {
  return request({
    url: '/eme/emeStandardLaws',
    method: 'post',
    data: data
  });
};

/**
 * 修改法律法规
 * @param data
 */
export const updateEmeStandardLaws = (data: EmeStandardLawsForm) => {
  return request({
    url: '/eme/emeStandardLaws',
    method: 'put',
    data: data
  });
};

/**
 * 删除法律法规
 * @param id
 */
export const delEmeStandardLaws = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeStandardLaws/' + id,
    method: 'delete'
  });
};
