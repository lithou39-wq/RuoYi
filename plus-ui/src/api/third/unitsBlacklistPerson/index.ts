import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsBlacklistPersonVO, UnitsBlacklistPersonForm, UnitsBlacklistPersonQuery } from '@/api/third/unitsBlacklistPerson/types';

/**
 * 查询黑名单管理-人员列表
 * @param query
 * @returns {*}
 */

export const listUnitsBlacklistPerson = (query?: UnitsBlacklistPersonQuery): AxiosPromise<UnitsBlacklistPersonVO[]> => {
  return request({
    url: '/third/unitsBlacklistPerson/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询黑名单管理-人员列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsBlacklistPerson = (query?: UnitsBlacklistPersonQuery): AxiosPromise<UnitsBlacklistPersonVO[]> => {
  return request({
    url: '/third/unitsBlacklistPerson/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询黑名单管理-人员详细
 * @param id
 */
export const getUnitsBlacklistPerson = (id: string | number): AxiosPromise<UnitsBlacklistPersonVO> => {
  return request({
    url: '/third/unitsBlacklistPerson/' + id,
    method: 'get'
  });
};

/**
 * 新增黑名单管理-人员
 * @param data
 */
export const addUnitsBlacklistPerson = (data: UnitsBlacklistPersonForm) => {
  return request({
    url: '/third/unitsBlacklistPerson',
    method: 'post',
    data: data
  });
};

/**
 * 修改黑名单管理-人员
 * @param data
 */
export const updateUnitsBlacklistPerson = (data: UnitsBlacklistPersonForm) => {
  return request({
    url: '/third/unitsBlacklistPerson',
    method: 'put',
    data: data
  });
};

/**
 * 删除黑名单管理-人员
 * @param id
 */
export const delUnitsBlacklistPerson = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsBlacklistPerson/' + id,
    method: 'delete'
  });
};
