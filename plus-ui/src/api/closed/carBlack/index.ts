import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { CarBlackVO, CarBlackForm, CarBlackQuery } from '@/api/closed/carBlack/types';

/**
 * 查询车辆黑名单信息列表
 * @param query
 * @returns {*}
 */

export const listCarBlack = (query?: CarBlackQuery): AxiosPromise<CarBlackVO[]> => {
  return request({
    url: '/closed/carBlack/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询车辆黑名单信息详细
 * @param id
 */
export const getCarBlack = (id: string | number): AxiosPromise<CarBlackVO> => {
  return request({
    url: '/closed/carBlack/' + id,
    method: 'get'
  });
};

/**
 * 新增车辆黑名单信息
 * @param data
 */
export const addCarBlack = (data: CarBlackForm) => {
  return request({
    url: '/closed/carBlack',
    method: 'post',
    data: data
  });
};

/**
 * 修改车辆黑名单信息
 * @param data
 */
export const updateCarBlack = (data: CarBlackForm) => {
  return request({
    url: '/closed/carBlack',
    method: 'put',
    data: data
  });
};

/**
 * 删除车辆黑名单信息
 * @param id
 */
export const delCarBlack = (id: string | number | Array<string | number>) => {
  return request({
    url: '/closed/carBlack/' + id,
    method: 'delete'
  });
};
