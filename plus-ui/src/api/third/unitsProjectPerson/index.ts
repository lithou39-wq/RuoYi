import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsProjectPersonVO, UnitsProjectPersonForm, UnitsProjectPersonQuery } from '@/api/third/unitsProjectPerson/types';

/**
 * 查询第三方单位项目人员列表
 * @param query
 * @returns {*}
 */

export const listUnitsProjectPerson = (query?: UnitsProjectPersonQuery): AxiosPromise<UnitsProjectPersonVO[]> => {
  return request({
    url: '/third/unitsProjectPerson/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位项目人员列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsProjectPerson = (query?: UnitsProjectPersonQuery): AxiosPromise<UnitsProjectPersonVO[]> => {
  return request({
    url: '/third/unitsProjectPerson/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位项目人员详细
 * @param id
 */
export const getUnitsProjectPerson = (id: string | number): AxiosPromise<UnitsProjectPersonVO> => {
  return request({
    url: '/third/unitsProjectPerson/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方单位项目人员
 * @param data
 */
export const addUnitsProjectPerson = (data: UnitsProjectPersonForm) => {
  return request({
    url: '/third/unitsProjectPerson',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方单位项目人员
 * @param data
 */
export const updateUnitsProjectPerson = (data: UnitsProjectPersonForm) => {
  return request({
    url: '/third/unitsProjectPerson',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方单位项目人员
 * @param id
 */
export const delUnitsProjectPerson = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsProjectPerson/' + id,
    method: 'delete'
  });
};
