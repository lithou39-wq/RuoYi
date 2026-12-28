import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CaseVO, CaseForm, CaseQuery } from '@/api/enforcement/case/types';

/**
 * 查询执法案件管理列表
 * @param query
 * @returns {*}
 */

export const listCase = (query?: CaseQuery): AxiosPromise<CaseVO[]> => {
  return request({
    url: '/enforcement/case/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询执法案件管理详细
 * @param id
 */
export const getCase = (id: string | number): AxiosPromise<CaseVO> => {
  return request({
    url: '/enforcement/case/' + id,
    method: 'get'
  });
};

/**
 * 新增执法案件管理
 * @param data
 */
export const addCase = (data: CaseForm) => {
  return request({
    url: '/enforcement/case',
    method: 'post',
    data: data
  });
};

/**
 * 修改执法案件管理
 * @param data
 */
export const updateCase = (data: CaseForm) => {
  return request({
    url: '/enforcement/case',
    method: 'put',
    data: data
  });
};

/**
 * 删除执法案件管理
 * @param id
 */
export const delCase = (id: string | number | Array<string | number>) => {
  return request({
    url: '/enforcement/case/' + id,
    method: 'delete'
  });
};
