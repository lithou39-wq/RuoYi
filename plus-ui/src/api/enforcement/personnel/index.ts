import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PersonnelVO, PersonnelForm, PersonnelQuery } from '@/api/enforcement/personnel/types';

/**
 * 查询执法人员列表
 * @param query
 * @returns {*}
 */

export const listPersonnel = (query?: PersonnelQuery): AxiosPromise<PersonnelVO[]> => {
  return request({
    url: '/enforcement/personnel/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询执法人员列表(全部)
 * @param query
 * @returns {*}
 */
export const listAllPersonnel = (query?: PersonnelQuery): AxiosPromise<PersonnelVO[]> => {
  return request({
    url: '/enforcement/personnel/listAll',
    method: 'get',
    params: query
  });
};

/**
 * 查询执法人员详细
 * @param id
 */
export const getPersonnel = (id: string | number): AxiosPromise<PersonnelVO> => {
  return request({
    url: '/enforcement/personnel/' + id,
    method: 'get'
  });
};

/**
 * 新增执法人员
 * @param data
 */
export const addPersonnel = (data: PersonnelForm) => {
  return request({
    url: '/enforcement/personnel',
    method: 'post',
    data: data
  });
};

/**
 * 修改执法人员
 * @param data
 */
export const updatePersonnel = (data: PersonnelForm) => {
  return request({
    url: '/enforcement/personnel',
    method: 'put',
    data: data
  });
};

/**
 * 删除执法人员
 * @param id
 */
export const delPersonnel = (id: string | number | Array<string | number>) => {
  return request({
    url: '/enforcement/personnel/' + id,
    method: 'delete'
  });
};
