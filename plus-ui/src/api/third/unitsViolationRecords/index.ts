import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsViolationRecordsVO, UnitsViolationRecordsForm, UnitsViolationRecordsQuery } from '@/api/third/unitsViolationRecords/types';

/**
 * 查询第三方违规记录登记列表
 * @param query
 * @returns {*}
 */

export const listUnitsViolationRecords = (query?: UnitsViolationRecordsQuery): AxiosPromise<UnitsViolationRecordsVO[]> => {
  return request({
    url: '/third/unitsViolationRecords/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方违规记录登记列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsViolationRecords = (query?: UnitsViolationRecordsQuery): AxiosPromise<UnitsViolationRecordsVO[]> => {
  return request({
    url: '/third/unitsViolationRecords/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方违规记录登记详细
 * @param id
 */
export const getUnitsViolationRecords = (id: string | number): AxiosPromise<UnitsViolationRecordsVO> => {
  return request({
    url: '/third/unitsViolationRecords/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方违规记录登记
 * @param data
 */
export const addUnitsViolationRecords = (data: UnitsViolationRecordsForm) => {
  return request({
    url: '/third/unitsViolationRecords',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方违规记录登记
 * @param data
 */
export const updateUnitsViolationRecords = (data: UnitsViolationRecordsForm) => {
  return request({
    url: '/third/unitsViolationRecords',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方违规记录登记
 * @param id
 */
export const delUnitsViolationRecords = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsViolationRecords/' + id,
    method: 'delete'
  });
};
