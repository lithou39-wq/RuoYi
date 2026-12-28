import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { PersonAccessRecordVO, PersonAccessRecordForm, PersonAccessRecordQuery } from '@/api/close/personAccessRecord/types';

/**
 * 查询人员通行记录列表
 * @param query
 * @returns {*}
 */

export const listPersonAccessRecord = (query?: PersonAccessRecordQuery): AxiosPromise<PersonAccessRecordVO[]> => {
  return request({
    url: '/close/personAccessRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询人员通行记录详细
 * @param id
 */
export const getPersonAccessRecord = (id: string | number): AxiosPromise<PersonAccessRecordVO> => {
  return request({
    url: '/close/personAccessRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增人员通行记录
 * @param data
 */
export const addPersonAccessRecord = (data: PersonAccessRecordForm) => {
  return request({
    url: '/close/personAccessRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改人员通行记录
 * @param data
 */
export const updatePersonAccessRecord = (data: PersonAccessRecordForm) => {
  return request({
    url: '/close/personAccessRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除人员通行记录
 * @param id
 */
export const delPersonAccessRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/close/personAccessRecord/' + id,
    method: 'delete'
  });
};
