import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { DutyRecordVO, DutyRecordForm, DutyRecordQuery } from '@/api/base/dutyRecord/types';

/**
 * 查询值班记录列表
 * @param query
 * @returns {*}
 */

export const listDutyRecord = (query?: DutyRecordQuery): AxiosPromise<DutyRecordVO[]> => {
  return request({
    url: '/base/dutyRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询值班记录列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllDutyRecord = (query?: DutyRecordQuery): AxiosPromise<DutyRecordVO[]> => {
  return request({
    url: '/base/dutyRecord/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询值班记录详细
 * @param id
 */
export const getDutyRecord = (id: string | number): AxiosPromise<DutyRecordVO> => {
  return request({
    url: '/base/dutyRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增值班记录
 * @param data
 */
export const addDutyRecord = (data: DutyRecordForm) => {
  return request({
    url: '/base/dutyRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改值班记录
 * @param data
 */
export const updateDutyRecord = (data: DutyRecordForm) => {
  return request({
    url: '/base/dutyRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除值班记录
 * @param id
 */
export const delDutyRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/dutyRecord/' + id,
    method: 'delete'
  });
};
