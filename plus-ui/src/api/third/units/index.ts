import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsVO, UnitsForm, UnitsQuery } from '@/api/third/units/types';

/**
 * 查询第三方单位列表
 * @param query
 * @returns {*}
 */

export const listUnits = (query?: UnitsQuery): AxiosPromise<UnitsVO[]> => {
  return request({
    url: '/third/units/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnits = (query?: UnitsQuery): AxiosPromise<UnitsVO[]> => {
  return request({
    url: '/third/units/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位详细
 * @param id
 */
export const getUnits = (id: string | number): AxiosPromise<UnitsVO> => {
  return request({
    url: '/third/units/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方单位
 * @param data
 */
export const addUnits = (data: UnitsForm) => {
  return request({
    url: '/third/units',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方单位
 * @param data
 */
export const updateUnits = (data: UnitsForm) => {
  return request({
    url: '/third/units',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方单位
 * @param id
 */
export const delUnits = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/units/' + id,
    method: 'delete'
  });
};
