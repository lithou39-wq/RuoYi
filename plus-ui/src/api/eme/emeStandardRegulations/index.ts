import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { EmeStandardRegulationsVO, EmeStandardRegulationsForm, EmeStandardRegulationsQuery } from '@/api/eme/emeStandardRegulations/types';

/**
 * 查询规章制度列表
 * @param query
 * @returns {*}
 */

export const listEmeStandardRegulations = (query?: EmeStandardRegulationsQuery): AxiosPromise<EmeStandardRegulationsVO[]> => {
  return request({
    url: '/eme/emeStandardRegulations/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询规章制度详细
 * @param id
 */
export const getEmeStandardRegulations = (id: string | number): AxiosPromise<EmeStandardRegulationsVO> => {
  return request({
    url: '/eme/emeStandardRegulations/' + id,
    method: 'get'
  });
};

/**
 * 新增规章制度
 * @param data
 */
export const addEmeStandardRegulations = (data: EmeStandardRegulationsForm) => {
  return request({
    url: '/eme/emeStandardRegulations',
    method: 'post',
    data: data
  });
};

/**
 * 修改规章制度
 * @param data
 */
export const updateEmeStandardRegulations = (data: EmeStandardRegulationsForm) => {
  return request({
    url: '/eme/emeStandardRegulations',
    method: 'put',
    data: data
  });
};

/**
 * 删除规章制度
 * @param id
 */
export const delEmeStandardRegulations = (id: string | number | Array<string | number>) => {
  return request({
    url: '/eme/emeStandardRegulations/' + id,
    method: 'delete'
  });
};
