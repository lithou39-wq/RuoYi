import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { UnitsProjectInfoVO, UnitsProjectInfoForm, UnitsProjectInfoQuery } from '@/api/third/unitsProjectInfo/types';

/**
 * 查询第三方单位项目基本信息列表
 * @param query
 * @returns {*}
 */

export const listUnitsProjectInfo = (query?: UnitsProjectInfoQuery): AxiosPromise<UnitsProjectInfoVO[]> => {
  return request({
    url: '/third/unitsProjectInfo/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位项目基本信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllUnitsProjectInfo = (query?: UnitsProjectInfoQuery): AxiosPromise<UnitsProjectInfoVO[]> => {
  return request({
    url: '/third/unitsProjectInfo/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询第三方单位项目基本信息详细
 * @param id
 */
export const getUnitsProjectInfo = (id: string | number): AxiosPromise<UnitsProjectInfoVO> => {
  return request({
    url: '/third/unitsProjectInfo/' + id,
    method: 'get'
  });
};

/**
 * 新增第三方单位项目基本信息
 * @param data
 */
export const addUnitsProjectInfo = (data: UnitsProjectInfoForm) => {
  return request({
    url: '/third/unitsProjectInfo',
    method: 'post',
    data: data
  });
};

/**
 * 修改第三方单位项目基本信息
 * @param data
 */
export const updateUnitsProjectInfo = (data: UnitsProjectInfoForm) => {
  return request({
    url: '/third/unitsProjectInfo',
    method: 'put',
    data: data
  });
};

/**
 * 删除第三方单位项目基本信息
 * @param id
 */
export const delUnitsProjectInfo = (id: string | number | Array<string | number>) => {
  return request({
    url: '/third/unitsProjectInfo/' + id,
    method: 'delete'
  });
};
