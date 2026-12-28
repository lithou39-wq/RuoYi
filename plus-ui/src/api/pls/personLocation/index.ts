import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PersonLocationVO, PersonLocationForm, PersonLocationQuery } from '@/api/pls/personLocation/types';

/**
 * 查询人员实时定位数据列表
 * @param query
 * @returns {*}
 */

export const listPersonLocation = (query?: PersonLocationQuery): AxiosPromise<PersonLocationVO[]> => {
  return request({
    url: '/pls/personLocation/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询人员实时定位数据详细
 * @param id
 */
export const getPersonLocation = (id: string | number): AxiosPromise<PersonLocationVO> => {
  return request({
    url: '/pls/personLocation/' + id,
    method: 'get'
  });
};

/**
 * 新增人员实时定位数据
 * @param data
 */
export const addPersonLocation = (data: PersonLocationForm) => {
  return request({
    url: '/pls/personLocation',
    method: 'post',
    data: data
  });
};

/**
 * 修改人员实时定位数据
 * @param data
 */
export const updatePersonLocation = (data: PersonLocationForm) => {
  return request({
    url: '/pls/personLocation',
    method: 'put',
    data: data
  });
};

/**
 * 删除人员实时定位数据
 * @param id
 */
export const delPersonLocation = (id: string | number | Array<string | number>) => {
  return request({
    url: '/pls/personLocation/' + id,
    method: 'delete'
  });
};
