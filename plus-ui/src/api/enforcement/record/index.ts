import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { RecordVO, RecordForm, RecordQuery } from '@/api/enforcement/record/types';

/**
 * 查询执法检查记录内容列表
 * @param query
 * @returns {*}
 */

export const listRecord = (query?: RecordQuery): AxiosPromise<RecordVO[]> => {
  return request({
    url: '/enforcement/record/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询执法检查记录内容详细
 * @param id
 */
export const getRecord = (id: string | number): AxiosPromise<RecordVO> => {
  return request({
    url: '/enforcement/record/' + id,
    method: 'get'
  });
};

/**
 * 新增执法检查记录内容
 * @param data
 */
export const addRecord = (data: RecordForm) => {
  return request({
    url: '/enforcement/record',
    method: 'post',
    data: data
  });
};

/**
 * 修改执法检查记录内容
 * @param data
 */
export const updateRecord = (data: RecordForm) => {
  return request({
    url: '/enforcement/record',
    method: 'put',
    data: data
  });
};

/**
 * 删除执法检查记录内容
 * @param id
 */
export const delRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/enforcement/record/' + id,
    method: 'delete'
  });
};
