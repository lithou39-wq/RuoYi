import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsProjectContractVO, UnitsProjectContractForm, UnitsProjectContractQuery } from '@/api/third/unitsProjectContract/types';

/**
 * 查询第三方单位项目合同列表
 * @param query
 * @returns {*}
 */

export const listUnitsProjectContract = (query?: UnitsProjectContractQuery): AxiosPromise<UnitsProjectContractVO[]> => {
  return request({
    url: '/third/unitsProjectContract/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位项目合同列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsProjectContract = (query?: UnitsProjectContractQuery): AxiosPromise<UnitsProjectContractVO[]> => {
  return request({
    url: '/third/unitsProjectContract/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位项目合同详细
 * @param id
 */
export const getUnitsProjectContract = (id: string | number): AxiosPromise<UnitsProjectContractVO> => {
  return request({
    url: '/third/unitsProjectContract/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方单位项目合同
 * @param data
 */
export const addUnitsProjectContract = (data: UnitsProjectContractForm) => {
  return request({
    url: '/third/unitsProjectContract',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方单位项目合同
 * @param data
 */
export const updateUnitsProjectContract = (data: UnitsProjectContractForm) => {
  return request({
    url: '/third/unitsProjectContract',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方单位项目合同
 * @param id
 */
export const delUnitsProjectContract = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsProjectContract/' + id,
    method: 'delete'
  });
};
