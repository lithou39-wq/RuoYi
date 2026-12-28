import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PersonVO, PersonForm, PersonQuery } from '@/api/base/person/types';

/**
 * 查询人员基础信息列表
 * @param query
 * @returns {*}
 */

export const listPerson = (query?: PersonQuery): AxiosPromise<PersonVO[]> => {
  return request({
    url: '/base/person/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询人员基础信息列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllPerson = (query?: PersonQuery): AxiosPromise<PersonVO[]> => {
  return request({
    url: '/base/person/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询人员基础信息详细
 * @param id
 */
export const getPerson = (id: string | number): AxiosPromise<PersonVO> => {
  return request({
    url: '/base/person/' + id,
    method: 'get'
  });
};

/**
 * 新增人员基础信息
 * @param data
 */
export const addPerson = (data: PersonForm) => {
  return request({
    url: '/base/person',
    method: 'post',
    data: data
  });
};

/**
 * 修改人员基础信息
 * @param data
 */
export const updatePerson = (data: PersonForm) => {
  return request({
    url: '/base/person',
    method: 'put',
    data: data
  });
};

/**
 * 删除人员基础信息
 * @param id
 */
export const delPerson = (id: string | number | Array<string | number>) => {
  return request({
    url: '/base/person/' + id,
    method: 'delete'
  });
};
