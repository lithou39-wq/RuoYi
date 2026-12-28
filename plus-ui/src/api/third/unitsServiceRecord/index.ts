import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsServiceRecordVO, UnitsServiceRecordForm, UnitsServiceRecordQuery } from '@/api/third/unitsServiceRecord/types';

/**
 * 查询第三方单位服务记录登记列表
 * @param query
 * @returns {*}
 */

export const listUnitsServiceRecord = (query?: UnitsServiceRecordQuery): AxiosPromise<UnitsServiceRecordVO[]> => {
  return request({
    url: '/third/unitsServiceRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位服务记录登记列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsServiceRecord = (query?: UnitsServiceRecordQuery): AxiosPromise<UnitsServiceRecordVO[]> => {
  return request({
    url: '/third/unitsServiceRecord/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位服务记录登记详细
 * @param id
 */
export const getUnitsServiceRecord = (id: string | number): AxiosPromise<UnitsServiceRecordVO> => {
  return request({
    url: '/third/unitsServiceRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方单位服务记录登记
 * @param data
 */
export const addUnitsServiceRecord = (data: UnitsServiceRecordForm) => {
  return request({
    url: '/third/unitsServiceRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方单位服务记录登记
 * @param data
 */
export const updateUnitsServiceRecord = (data: UnitsServiceRecordForm) => {
  return request({
    url: '/third/unitsServiceRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方单位服务记录登记
 * @param id
 */
export const delUnitsServiceRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsServiceRecord/' + id,
    method: 'delete'
  });
};
