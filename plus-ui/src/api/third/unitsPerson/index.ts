import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsPersonVO, UnitsPersonForm, UnitsPersonQuery } from '@/api/third/unitsPerson/types';

/**
 * 查询第三方单位人员列表
 * @param query
 * @returns {*}
 */

export const listUnitsPerson = (query?: UnitsPersonQuery): AxiosPromise<UnitsPersonVO[]> => {
  return request({
    url: '/third/unitsPerson/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位人员列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsPerson = (query?: UnitsPersonQuery): AxiosPromise<UnitsPersonVO[]> => {
  return request({
    url: '/third/unitsPerson/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位人员详细
 * @param id
 */
export const getUnitsPerson = (id: string | number): AxiosPromise<UnitsPersonVO> => {
  return request({
    url: '/third/unitsPerson/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方单位人员
 * @param data
 */
export const addUnitsPerson = (data: UnitsPersonForm) => {
  return request({
    url: '/third/unitsPerson',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方单位人员
 * @param data
 */
export const updateUnitsPerson = (data: UnitsPersonForm) => {
  return request({
    url: '/third/unitsPerson',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方单位人员
 * @param id
 */
export const delUnitsPerson = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsPerson/' + id,
    method: 'delete'
  });
};
