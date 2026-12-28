import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CarAccessRecordVO, CarAccessRecordForm, CarAccessRecordQuery } from '@/api/close/carAccessRecord/types';

/**
 * 查询车辆通行记录列表
 * @param query
 * @returns {*}
 */

export const listCarAccessRecord = (query?: CarAccessRecordQuery): AxiosPromise<CarAccessRecordVO[]> => {
  return request({
    url: '/close/carAccessRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询车辆通行记录详细
 * @param id
 */
export const getCarAccessRecord = (id: string | number): AxiosPromise<CarAccessRecordVO> => {
  return request({
    url: '/close/carAccessRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增车辆通行记录
 * @param data
 */
export const addCarAccessRecord = (data: CarAccessRecordForm) => {
  return request({
    url: '/close/carAccessRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改车辆通行记录
 * @param data
 */
export const updateCarAccessRecord = (data: CarAccessRecordForm) => {
  return request({
    url: '/close/carAccessRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除车辆通行记录
 * @param id
 */
export const delCarAccessRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/close/carAccessRecord/' + id,
    method: 'delete'
  });
};
