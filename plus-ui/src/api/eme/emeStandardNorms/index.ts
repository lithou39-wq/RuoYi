import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeStandardNormsVO, EmeStandardNormsForm, EmeStandardNormsQuery } from '@/api/eme/emeStandardNorms/types';

/**
 * 查询标准规范列表
 * @param query
 * @returns {*}
 */

export const listEmeStandardNorms = (query?: EmeStandardNormsQuery): AxiosPromise<EmeStandardNormsVO[]> => {
  return request({
    url: '/eme/emeStandardNorms/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询标准规范详细
 * @param id
 */
export const getEmeStandardNorms = (id: string | number): AxiosPromise<EmeStandardNormsVO> => {
  return request({
    url: '/eme/emeStandardNorms/' + id,
    method: 'get'
  });
};

/**
 * 新增标准规范
 * @param data
 */
export const addEmeStandardNorms = (data: EmeStandardNormsForm) => {
  return request({
    url: '/eme/emeStandardNorms',
    method: 'post',
    data: data
  });
};

/**
 * 修改标准规范
 * @param data
 */
export const updateEmeStandardNorms = (data: EmeStandardNormsForm) => {
  return request({
    url: '/eme/emeStandardNorms',
    method: 'put',
    data: data
  });
};

/**
 * 删除标准规范
 * @param id
 */
export const delEmeStandardNorms = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeStandardNorms/' + id,
    method: 'delete'
  });
};
