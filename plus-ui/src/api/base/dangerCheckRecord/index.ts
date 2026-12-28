import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DangerCheckRecordVO, DangerCheckRecordForm, DangerCheckRecordQuery } from '@/api/base/dangerCheckRecord/types';

/**
 * 查询重大危险源抽查记录列表
 * @param query
 * @returns {*}
 */

export const listDangerCheckRecord = (query?: DangerCheckRecordQuery): AxiosPromise<DangerCheckRecordVO[]> => {
  return request({
    url: '/base/dangerCheckRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询重大危险源抽查记录详细
 * @param id
 */
export const getDangerCheckRecord = (id: string | number): AxiosPromise<DangerCheckRecordVO> => {
  return request({
    url: '/base/dangerCheckRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增重大危险源抽查记录
 * @param data
 */
export const addDangerCheckRecord = (data: DangerCheckRecordForm) => {
  return request({
    url: '/base/dangerCheckRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改重大危险源抽查记录
 * @param data
 */
export const updateDangerCheckRecord = (data: DangerCheckRecordForm) => {
  return request({
    url: '/base/dangerCheckRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除重大危险源抽查记录
 * @param id
 */
export const delDangerCheckRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/dangerCheckRecord/' + id,
    method: 'delete'
  });
};
